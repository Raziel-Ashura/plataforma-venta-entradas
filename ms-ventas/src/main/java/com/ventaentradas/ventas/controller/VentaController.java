package com.ventaentradas.ventas.controller;

import com.ventaentradas.ventas.dto.VentaRequest;
import com.ventaentradas.ventas.dto.VentaResponse;
import com.ventaentradas.ventas.service.VentaService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    private final VentaService ventaService;

    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    @PostMapping
    public ResponseEntity<VentaResponse> crearVenta(
            @Valid @RequestBody VentaRequest request) {

        VentaResponse response =
                ventaService.crearVenta(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VentaResponse> obtenerVenta(
            @PathVariable("id") Long id) {

        VentaResponse response =
                ventaService.obtenerVenta(id);

        return ResponseEntity.ok(response);
    }

}
