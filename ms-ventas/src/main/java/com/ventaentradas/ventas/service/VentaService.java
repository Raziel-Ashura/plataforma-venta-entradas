package com.ventaentradas.ventas.service;

import com.ventaentradas.ventas.client.EventoClient;
import com.ventaentradas.ventas.dto.EventoResponse;
import com.ventaentradas.ventas.dto.VentaRequest;
import com.ventaentradas.ventas.dto.VentaResponse;
import com.ventaentradas.ventas.entity.Venta;
import com.ventaentradas.ventas.repository.VentaRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;

@Service
public class VentaService {

    private final VentaRepository ventaRepository;
    private final EventoClient eventoClient;

    public VentaService(
            VentaRepository ventaRepository,
            EventoClient eventoClient) {

        this.ventaRepository = ventaRepository;
        this.eventoClient = eventoClient;
    }

    @Transactional
    public VentaResponse crearVenta(VentaRequest request) {

        EventoResponse evento =
                eventoClient.obtenerEvento(request.eventoId());

        BigDecimal precioUnitario = evento.precio();

        if (precioUnitario == null ||
                precioUnitario.signum() < 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Precio del evento no valido"
            );
        }

        BigDecimal total = precioUnitario.multiply(
                BigDecimal.valueOf(request.cantidad())
        );

        Venta venta = new Venta(
                evento.id(),
                request.usuarioId(),
                request.cantidad(),
                precioUnitario,
                total
        );

        Venta ventaGuardada = ventaRepository.save(venta);

        return convertirResponse(ventaGuardada, evento);
    }

    @Transactional(readOnly = true)
    public VentaResponse obtenerVenta(Long id) {

        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Venta no encontrada"
                ));

        EventoResponse evento =
                eventoClient.obtenerEvento(venta.getEventoId());

        return convertirResponse(venta, evento);
    }

    private VentaResponse convertirResponse(
            Venta venta,
            EventoResponse evento) {

        return new VentaResponse(
                venta.getId(),
                venta.getEventoId(),
                evento.nombre(),
                evento.fecha(),
                venta.getUsuarioId(),
                venta.getCantidad(),
                venta.getPrecioUnitario(),
                venta.getTotal()
        );
    }

}
