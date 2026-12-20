package com.ventaentradas.mensajeria.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PublicarMensajeRequest(

    @NotNull(message = "El identificador de la venta es obligatorio")
    @Positive(message = "El identificador de la venta debe ser positivo")
    Long ventaId

) {
}
