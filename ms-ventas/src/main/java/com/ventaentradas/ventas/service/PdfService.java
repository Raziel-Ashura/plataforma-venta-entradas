package com.ventaentradas.ventas.service;

import com.ventaentradas.ventas.dto.VentaResponse;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Service
public class PdfService {

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public byte[] generarComprobante(VentaResponse venta) {

        NumberFormat formatoMoneda =
                NumberFormat.getCurrencyInstance(
                        Locale.forLanguageTag("es-CL")
                );

        formatoMoneda.setMinimumFractionDigits(0);
        formatoMoneda.setMaximumFractionDigits(2);

        try (
                PDDocument documento = new PDDocument();
                ByteArrayOutputStream salida =
                        new ByteArrayOutputStream()
        ) {

            PDPage pagina = new PDPage(PDRectangle.A4);
            documento.addPage(pagina);

            PDType1Font fuenteNormal = new PDType1Font(
                    Standard14Fonts.FontName.HELVETICA
            );

            PDType1Font fuenteNegrita = new PDType1Font(
                    Standard14Fonts.FontName.HELVETICA_BOLD
            );

            try (
                    PDPageContentStream contenido =
                            new PDPageContentStream(
                                    documento, pagina
                            )
            ) {

                escribirTexto(
                        contenido, fuenteNegrita, 17,
                        50, 780,
                        "PLATAFORMA DE VENTA DE ENTRADAS"
                );

                escribirTexto(
                        contenido, fuenteNegrita, 15,
                        50, 745,
                        "COMPROBANTE DE COMPRA"
                );

                dibujarLinea(contenido, 725);

                escribirTexto(
                        contenido, fuenteNormal, 12,
                        50, 695,
                        "Numero de venta: " + venta.id()
                );

                escribirTexto(
                        contenido, fuenteNormal, 12,
                        50, 670,
                        "ID del evento: " + venta.eventoId()
                );

                escribirTexto(
                        contenido, fuenteNormal, 12,
                        50, 645,
                        "Evento: " + venta.nombreEvento()
                );

                escribirTexto(
                        contenido, fuenteNormal, 12,
                        50, 620,
                        "Fecha del evento: "
                                + venta.fechaEvento()
                                .format(FORMATO_FECHA)
                );

                escribirTexto(
                        contenido, fuenteNormal, 12,
                        50, 595,
                        "Usuario: " + venta.usuarioId()
                );

                dibujarLinea(contenido, 575);

                escribirTexto(
                        contenido, fuenteNormal, 12,
                        50, 545,
                        "Cantidad de entradas: "
                                + venta.cantidad()
                );

                escribirTexto(
                        contenido, fuenteNormal, 12,
                        50, 520,
                        "Precio unitario: "
                                + formatoMoneda.format(
                                        venta.precioUnitario()
                                )
                );

                dibujarLinea(contenido, 500);

                escribirTexto(
                        contenido, fuenteNegrita, 18,
                        50, 465,
                        "TOTAL: "
                                + formatoMoneda.format(
                                        venta.total()
                                )
                );

                dibujarLinea(contenido, 440);

                escribirTexto(
                        contenido, fuenteNormal, 10,
                        50, 410,
                        "Comprobante generado por la "
                                + "Plataforma de Venta de Entradas."
                );
            }

            documento.save(salida);

            return salida.toByteArray();

        } catch (IOException | IllegalArgumentException ex) {

            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al generar comprobante PDF",
                    ex
            );
        }
    }

    private void escribirTexto(
            PDPageContentStream contenido,
            PDType1Font fuente,
            float tamano,
            float x,
            float y,
            String texto
    ) throws IOException {

        contenido.beginText();
        contenido.setFont(fuente, tamano);
        contenido.newLineAtOffset(x, y);
        contenido.showText(texto);
        contenido.endText();
    }

    private void dibujarLinea(
            PDPageContentStream contenido,
            float y
    ) throws IOException {

        contenido.setLineWidth(0.5f);
        contenido.moveTo(50, y);
        contenido.lineTo(545, y);
        contenido.stroke();
    }
}
