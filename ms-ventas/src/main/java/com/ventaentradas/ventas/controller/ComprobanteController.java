package com.ventaentradas.ventas.controller;

import com.ventaentradas.ventas.dto.ComprobanteResponse;
import com.ventaentradas.ventas.service.ComprobanteService;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ventas")
public class ComprobanteController {

    private final ComprobanteService comprobanteService;

    public ComprobanteController(
            ComprobanteService comprobanteService
    ) {
        this.comprobanteService = comprobanteService;
    }

    @PostMapping("/{id}/comprobante")
    public ResponseEntity<ComprobanteResponse> generarComprobante(
            @PathVariable("id") Long id
    ) {

        ComprobanteResponse respuesta =
                comprobanteService.generarComprobante(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(respuesta);
    }

    @GetMapping(
            value = "/{id}/comprobante",
            produces = MediaType.APPLICATION_PDF_VALUE
    )
    public ResponseEntity<byte[]> descargarComprobante(
            @PathVariable("id") Long id
    ) {

        byte[] contenido =
                comprobanteService.descargarComprobante(id);

        String nombreArchivo = "venta-" + id + ".pdf";

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\""
                                + nombreArchivo + "\""
                )
                .contentLength(contenido.length)
                .body(contenido);
    }
}
