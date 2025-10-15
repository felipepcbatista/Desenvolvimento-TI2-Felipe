package com.duzepesqueiro.domain.evento.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.duzepesqueiro.domain.evento.dto.EventoDTO;
import com.duzepesqueiro.domain.evento.model.EventoModel;
import com.duzepesqueiro.domain.evento.repository.EventoRepository;
import com.duzepesqueiro.domain.evento.dto.EventoInscricaoDTO;
import com.duzepesqueiro.domain.evento.model.EventoInscricaoModel;
import com.duzepesqueiro.domain.evento.repository.EventoInscricaoRepository;

@Service
public class EventoService {

    private final EventoRepository eventoRepository;
    private final EventoInscricaoRepository inscricaoRepository;

    public EventoService(EventoRepository eventoRepository, EventoInscricaoRepository inscricaoRepository) {
        this.eventoRepository = eventoRepository;
        this.inscricaoRepository = inscricaoRepository;
    }

    // --- Listar todos os eventos ---
    public List<EventoDTO> listarTodos() {
        return eventoRepository.findAll()
                .stream()
                .map(EventoDTO::fromEntity)
                .collect(Collectors.toList());
    }

    // --- Buscar evento por ID ---
    public EventoDTO buscarPorId(Long id) {
        EventoModel evento = eventoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));
        return EventoDTO.fromEntity(evento);
    }

    // --- Criar novo evento ---
    public EventoDTO criar(EventoDTO dto) {
        EventoModel evento = dto.toEntity();
        eventoRepository.save(evento);
        return EventoDTO.fromEntity(evento);
    }

    // --- Atualizar evento existente ---
    public EventoDTO atualizar(Long id, EventoDTO dto) {
        EventoModel evento = eventoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));

        evento.setTitle(dto.getTitle());
        evento.setDate(dto.getDate());
        evento.setTime(dto.getTime());
        evento.setLocation(dto.getLocation());
        evento.setDescription(dto.getDescription());
        evento.setRules(dto.getRules());
        evento.setCurrentAttendees(dto.getCurrentAttendees());
        evento.setTotalCapacity(dto.getTotalCapacity());
        evento.setImage(dto.getImage());

        eventoRepository.save(evento);
        return EventoDTO.fromEntity(evento);
    }

    // --- Deletar evento por ID ---
    public void deletar(Long id) {
        if (!eventoRepository.existsById(id)) {
            throw new RuntimeException("Evento não encontrado");
        }
        eventoRepository.deleteById(id);
    }

    public List<EventoDTO> filtrar(String title, String date, String time, Integer capacity) {
        List<EventoModel> eventos = eventoRepository.filtrarEventos(title, date, time, capacity);
        return eventos.stream()
                .map(EventoDTO::fromEntity)
                .collect(Collectors.toList());
    }

    // --- Inscrever usuário em evento ---
    public String inscreverUsuario(Long eventoId, EventoInscricaoDTO dto) {
        EventoModel evento = eventoRepository.findById(eventoId)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));

        // Verifica capacidade
        if (evento.getCurrentAttendees() >= evento.getTotalCapacity()) {
            throw new RuntimeException("Evento está lotado!");
        }

        // --------- Inscrever no evento ---------
        EventoInscricaoModel inscricao = dto.toEntity(evento);
        inscricaoRepository.save(inscricao);

        // Atualiza quantidade de inscritos
        evento.setCurrentAttendees(evento.getCurrentAttendees() + 1);
        eventoRepository.save(evento);

        return "Usuário " + dto.getNome() + " inscrito com sucesso no evento " + evento.getTitle();
    }
}
