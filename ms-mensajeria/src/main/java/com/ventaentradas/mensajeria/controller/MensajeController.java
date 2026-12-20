package com.ventaentradas.mensajeria.controller;

import com.ventaentradas.mensajeria.dto.PublicarMensajeRequest;
import com.ventaentradas.mensajeria.dto.VentaMensaje;
import com.ventaentradas.mensajeria.dto.MensajeResponse;
import com.ventaentradas.mensajeria.service.MensajeService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mensajes")
public class MensajeController {

    private final MensajeService mensajeService;

    public MensajeController(MensajeService mensajeService) {
        this.mensajeService = mensajeService;
    }

    @PostMapping("/publicar")
    public ResponseEntity<VentaMensaje> publicarMensaje(
            @Valid @RequestBody PublicarMensajeRequest request) {

        VentaMensaje mensaje =
                mensajeService.publicarMensaje(request);

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(mensaje);
    }

    @PostMapping("/consumir")
    public ResponseEntity<MensajeResponse> consumirMensaje() {

        return mensajeService.consumirMensaje()
                .map(ResponseEntity::ok)
                .orElseGet(() ->
                        ResponseEntity.noContent().build()
                );
    }

}
