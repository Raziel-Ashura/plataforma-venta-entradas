package com.ventaentradas.ventas.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VentaResponse(

        Long id,
        Long eventoId,
        String nombreEvento,
        LocalDateTime fechaEvento,
        String usuarioId,
        Long cantidad,
        BigDecimal precioUnitario,
        BigDecimal total

) {
}
