package com.ventaentradas.mensajeria.client;

import com.ventaentradas.mensajeria.dto.VentaResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

@Component
public class VentaClient {

    private final RestClient restClient;

    public VentaClient(
            RestClient.Builder builder,
            @Value("${services.ventas.url}") String ventasUrl) {

        this.restClient = builder
                .baseUrl(ventasUrl)
                .build();
    }

    public VentaResponse obtenerVenta(Long ventaId) {

        try {

            VentaResponse venta = restClient
                    .get()
                    .uri("/api/ventas/{id}", ventaId)
                    .retrieve()
                    .body(VentaResponse.class);

            if (venta == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY,
                        "Respuesta vacia del microservicio de ventas"
                );
            }

            return venta;

        } catch (HttpClientErrorException.NotFound ex) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Venta no encontrada"
            );

        } catch (ResourceAccessException ex) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Microservicio de ventas no disponible"
            );

        } catch (RestClientException ex) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Error de comunicacion con ms-ventas"
            );
        }
    }

}
