package com.ventaentradas.ventas.service;

import com.ventaentradas.ventas.dto.ComprobanteResponse;
import com.ventaentradas.ventas.dto.VentaResponse;
import com.ventaentradas.ventas.entity.Venta;
import com.ventaentradas.ventas.repository.VentaRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ComprobanteService {

    private final VentaRepository ventaRepository;
    private final VentaService ventaService;
    private final PdfService pdfService;
    private final S3StorageService s3StorageService;

    public ComprobanteService(
            VentaRepository ventaRepository,
            VentaService ventaService,
            PdfService pdfService,
            S3StorageService s3StorageService
    ) {
        this.ventaRepository = ventaRepository;
        this.ventaService = ventaService;
        this.pdfService = pdfService;
        this.s3StorageService = s3StorageService;
    }

    @Transactional
    public ComprobanteResponse generarComprobante(
            Long ventaId
    ) {

        Venta venta = ventaRepository.findById(ventaId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Venta no encontrada"
                        )
                );

        VentaResponse informacionVenta =
                ventaService.obtenerVenta(ventaId);

        byte[] contenidoPdf =
                pdfService.generarComprobante(
                        informacionVenta
                );

        String s3Key =
                s3StorageService.almacenarComprobante(
                        ventaId,
                        contenidoPdf
                );

        venta.setS3Key(s3Key);

        ventaRepository.saveAndFlush(venta);

        return new ComprobanteResponse(
                ventaId,
                "venta-" + ventaId + ".pdf",
                s3Key
        );
    }

    @Transactional(readOnly = true)
    public byte[] descargarComprobante(Long ventaId) {

        Venta venta = ventaRepository.findById(ventaId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Venta no encontrada"
                        )
                );

        String s3Key = venta.getS3Key();

        if (s3Key == null || s3Key.isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "La venta no tiene un comprobante generado"
            );
        }

        return s3StorageService.descargarComprobante(
                s3Key
        );
    }
}
