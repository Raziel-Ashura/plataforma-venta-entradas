package com.ventaentradas.mensajeria.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.GetResponse;

import com.ventaentradas.mensajeria.dto.MensajeResponse;
import com.ventaentradas.mensajeria.dto.VentaMensaje;
import com.ventaentradas.mensajeria.entity.MensajeVenta;
import com.ventaentradas.mensajeria.repository.MensajeVentaRepository;

import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;
import java.util.Optional;

@Component
public class VentaConsumer {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;
    private final MensajeVentaRepository repository;
    private final TransactionTemplate transactionTemplate;
    private final String nombreCola;

    public VentaConsumer(
            RabbitTemplate rabbitTemplate,
            ObjectMapper objectMapper,
            MensajeVentaRepository repository,
            PlatformTransactionManager transactionManager,
            @Value("${app.rabbitmq.queue}") String nombreCola) {

        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
        this.repository = repository;
        this.nombreCola = nombreCola;

        this.transactionTemplate =
                new TransactionTemplate(transactionManager);

        this.transactionTemplate.setPropagationBehavior(
                TransactionDefinition.PROPAGATION_REQUIRES_NEW
        );
    }

    public Optional<MensajeResponse> consumir() {

        try {

            return rabbitTemplate.execute(channel -> {

                GetResponse respuesta =
                        channel.basicGet(nombreCola, false);

                if (respuesta == null) {
                    return Optional.empty();
                }

                long deliveryTag = respuesta
                        .getEnvelope()
                        .getDeliveryTag();

                MensajeResponse resultado;

                try {

                    String contenido = new String(
                            respuesta.getBody(),
                            StandardCharsets.UTF_8
                    );

                    VentaMensaje mensaje =
                            objectMapper.readValue(
                                    contenido,
                                    VentaMensaje.class
                            );

                    if (mensaje == null
                            || mensaje.ventaId() == null
                            || mensaje.ventaId() <= 0) {

                        throw new IllegalArgumentException(
                                "Identificador de venta invalido"
                        );
                    }

                    resultado = transactionTemplate.execute(status -> {

                        MensajeVenta entidad = new MensajeVenta(
                                mensaje.ventaId(),
                                contenido
                        );

                        MensajeVenta guardado =
                                repository.saveAndFlush(entidad);

                        return new MensajeResponse(
                                guardado.getId(),
                                guardado.getVentaId(),
                                mensaje,
                                guardado.getFechaProcesamiento()
                        );
                    });

                } catch (JsonProcessingException | RuntimeException ex) {

                    channel.basicNack(
                            deliveryTag,
                            false,
                            true
                    );

                    throw new ResponseStatusException(
                            HttpStatus.INTERNAL_SERVER_ERROR,
                            "Error al procesar mensaje de venta",
                            ex
                    );
                }

                channel.basicAck(deliveryTag, false);

                return Optional.of(resultado);
            });

        } catch (AmqpException ex) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Error de comunicacion con RabbitMQ",
                    ex
            );
        }
    }

}
