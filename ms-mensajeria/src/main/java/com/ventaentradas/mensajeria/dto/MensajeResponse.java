package com.ventaentradas.mensajeria.dto;

import java.time.OffsetDateTime;

public record MensajeResponse(

    Long id,
    Long ventaId,
    VentaMensaje contenido,
    OffsetDateTime fechaProcesamiento

) {
}
