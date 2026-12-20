package com.ventaentradas.mensajeria.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VentaMensaje(

    Long ventaId,
    Long eventoId,
    String nombreEvento,
    LocalDateTime fechaEvento,
    String usuarioId,
    Long cantidad,
    BigDecimal precioUnitario,
    BigDecimal total

) {
}
