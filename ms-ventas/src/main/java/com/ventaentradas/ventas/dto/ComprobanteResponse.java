package com.ventaentradas.ventas.dto;

public record ComprobanteResponse(
        Long ventaId,
        String nombreArchivo,
        String s3Key
) {
}
