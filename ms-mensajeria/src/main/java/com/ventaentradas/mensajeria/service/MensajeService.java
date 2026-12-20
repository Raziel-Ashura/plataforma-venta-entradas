package com.ventaentradas.mensajeria.service;

import com.ventaentradas.mensajeria.client.VentaClient;
import com.ventaentradas.mensajeria.consumer.VentaConsumer;
import com.ventaentradas.mensajeria.producer.VentaProducer;

import com.ventaentradas.mensajeria.dto.PublicarMensajeRequest;
import com.ventaentradas.mensajeria.dto.VentaResponse;
import com.ventaentradas.mensajeria.dto.VentaMensaje;
import com.ventaentradas.mensajeria.dto.MensajeResponse;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MensajeService {

    private final VentaClient ventaClient;
    private final VentaProducer ventaProducer;
    private final VentaConsumer ventaConsumer;

    public MensajeService(
            VentaClient ventaClient,
            VentaProducer ventaProducer,
            VentaConsumer ventaConsumer) {

        this.ventaClient = ventaClient;
        this.ventaProducer = ventaProducer;
        this.ventaConsumer = ventaConsumer;
    }

    public VentaMensaje publicarMensaje(
            PublicarMensajeRequest request) {

        VentaResponse venta =
                ventaClient.obtenerVenta(request.ventaId());

        VentaMensaje mensaje = new VentaMensaje(
                venta.id(),
                venta.eventoId(),
                venta.nombreEvento(),
                venta.fechaEvento(),
                venta.usuarioId(),
                venta.cantidad(),
                venta.precioUnitario(),
                venta.total()
        );

        ventaProducer.publicar(mensaje);

        return mensaje;
    }

    public Optional<MensajeResponse> consumirMensaje() {

        return ventaConsumer.consumir();
    }

}
