package com.ventaentradas.eventos.controller;

import com.ventaentradas.eventos.dto.EventoRequest;
import com.ventaentradas.eventos.dto.EventoResponse;
import com.ventaentradas.eventos.service.EventoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping
    public ResponseEntity<List<EventoResponse>> listarEventos() {

        return ResponseEntity.ok(
                eventoService.listarEventos()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventoResponse> obtenerEvento(
            @PathVariable("id") Long id) {

        return ResponseEntity.ok(
                eventoService.obtenerEvento(id)
        );
    }

    @PostMapping
    public ResponseEntity<EventoResponse> crearEvento(
            @Valid @RequestBody EventoRequest request) {

        EventoResponse evento = eventoService.crearEvento(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(evento);
    }
}
