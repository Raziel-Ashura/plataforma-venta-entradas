package com.ventaentradas.mensajeria.producer;

import com.ventaentradas.mensajeria.dto.VentaMensaje;

import org.springframework.amqp.AmqpException;
import org.springframework.amqp.core.MessageDeliveryMode;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class VentaProducer {

    private final RabbitTemplate rabbitTemplate;
    private final String nombreCola;

    public VentaProducer(
            RabbitTemplate rabbitTemplate,
            @Value("${app.rabbitmq.queue}") String nombreCola) {

        this.rabbitTemplate = rabbitTemplate;
        this.nombreCola = nombreCola;
    }

    public void publicar(VentaMensaje mensaje) {

        try {

            rabbitTemplate.convertAndSend(
                    "",
                    nombreCola,
                    mensaje,
                    message -> {

                        message.getMessageProperties()
                                .setDeliveryMode(
                                        MessageDeliveryMode.PERSISTENT
                                );

                        return message;
                    }
            );

        } catch (AmqpException ex) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Error al publicar mensaje en RabbitMQ",
                    ex
            );
        }
    }

}
