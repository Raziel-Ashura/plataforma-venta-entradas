package com.ventaentradas.eventos.service;

import com.ventaentradas.eventos.dto.EventoRequest;
import com.ventaentradas.eventos.dto.EventoResponse;
import com.ventaentradas.eventos.entity.Evento;
import com.ventaentradas.eventos.repository.EventoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EventoService {

    private final EventoRepository eventoRepository;

    public EventoService(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    @Transactional(readOnly = true)
    public List<EventoResponse> listarEventos() {

        return eventoRepository.findAll()
                .stream()
                .map(this::convertirResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public EventoResponse obtenerEvento(Long id) {

        Evento evento = eventoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Evento no encontrado"
                ));

        return convertirResponse(evento);
    }

    @Transactional
    public EventoResponse crearEvento(EventoRequest request) {

        Evento evento = new Evento(
                request.nombre(),
                request.fecha(),
                request.precio()
        );

        Evento eventoGuardado = eventoRepository.save(evento);

        return convertirResponse(eventoGuardado);
    }

    private EventoResponse convertirResponse(Evento evento) {

        return new EventoResponse(
                evento.getId(),
                evento.getNombre(),
                evento.getFecha(),
                evento.getPrecio()
        );
    }
}
