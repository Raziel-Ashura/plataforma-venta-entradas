package com.ventaentradas.ventas.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EventoResponse(

        Long id,
        String nombre,
        LocalDateTime fecha,
        BigDecimal precio

) {
}
