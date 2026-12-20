package com.ventaentradas.ventas.client;

import com.ventaentradas.ventas.dto.EventoResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

@Component
public class EventoClient {

    private final RestClient restClient;

    public EventoClient(
            RestClient.Builder builder,
            @Value("${services.eventos.url}") String eventosUrl) {

        this.restClient = builder
                .baseUrl(eventosUrl)
                .build();
    }

    public EventoResponse obtenerEvento(Long eventoId) {

        try {

            EventoResponse evento = restClient.get()
                    .uri("/api/eventos/{id}", eventoId)
                    .retrieve()
                    .body(EventoResponse.class);

            if (evento == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY,
                        "Respuesta vacia del microservicio de eventos"
                );
            }

            return evento;

        } catch (HttpClientErrorException.NotFound ex) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Evento no encontrado"
            );

        } catch (ResourceAccessException ex) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Microservicio de eventos no disponible"
            );

        } catch (RestClientException ex) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Error de comunicacion con ms-eventos"
            );
        }
    }

}
