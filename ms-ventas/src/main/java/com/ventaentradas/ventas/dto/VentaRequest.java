package com.ventaentradas.ventas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Max;

public record VentaRequest(

        @NotNull(message = "El identificador del evento es obligatorio")
        @Positive(message = "El identificador del evento debe ser positivo")
        Long eventoId,

        @NotBlank(message = "El identificador del usuario es obligatorio")
        @Size(max = 255,
              message = "El identificador del usuario no puede superar los 255 caracteres")
        String usuarioId,

        @NotNull(message = "La cantidad de entradas es obligatoria")
        @Positive(message = "La cantidad de entradas debe ser mayor que cero")
        @Max(value = 9999999999L,
             message = "La cantidad supera el limite permitido")
        Long cantidad

) {
}
