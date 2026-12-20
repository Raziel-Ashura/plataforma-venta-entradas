package com.ventaentradas.eventos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EventoRequest(

    @NotBlank(message = "El nombre del evento es obligatorio")
    @Size(max = 200, message = "El nombre no puede superar los 200 caracteres")
    String nombre,

    @NotNull(message = "La fecha del evento es obligatoria")
    LocalDateTime fecha,

    @NotNull(message = "El precio del evento es obligatorio")
    @DecimalMin(value = "0.00", message = "El precio no puede ser negativo")
    @Digits(integer = 10, fraction = 2,
            message = "El precio admite hasta 10 enteros y 2 decimales")
    BigDecimal precio

) {
}
