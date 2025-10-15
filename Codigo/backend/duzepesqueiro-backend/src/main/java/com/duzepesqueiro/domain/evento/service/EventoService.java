package com.duzepesqueiro.domain.evento.service;

import com.duzepesqueiro.application.exception.BusinessException;
import com.duzepesqueiro.application.exception.ResourceNotFoundException;
import com.duzepesqueiro.domain.evento.dto.EventoDTO;
import com.duzepesqueiro.domain.evento.dto.EventoInscricaoDTO;
import com.duzepesqueiro.domain.evento.model.EventoInscricaoModel;
import com.duzepesqueiro.domain.evento.model.EventoModel;
import com.duzepesqueiro.domain.evento.model.StatusEvento;
import com.duzepesqueiro.domain.evento.repository.EventoRepository;
import org.springframework.stereotype.Service;
import com.duzepesqueiro.domain.administrativo.dto.DashboardKpiDTO;
import com.duzepesqueiro.domain.cliente.model.Cliente;
import com.duzepesqueiro.domain.cliente.repository.ClienteRepository;
import com.duzepesqueiro.domain.evento.repository.EventoInscricaoRepository;
import com.duzepesqueiro.domain.evento.dto.LogAlteracaoDTO;
import org.springframework.data.jpa.domain.Specification;
import com.duzepesqueiro.domain.evento.repository.LogAlteracaoEventoRepository;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.criteria.Predicate;
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EventoService {

    private final EventoRepository eventoRepository;
    private final EventoInscricaoRepository eventoInscricaoRepository;
    private final LogAlteracaoEventoRepository logAlteracaoEventoRepository;
    private final ClienteRepository clienteRepository;

    public EventoService(EventoRepository eventoRepository,
            EventoInscricaoRepository eventoInscricaoRepository,
            LogAlteracaoEventoRepository logAlteracaoEventoRepository,
            ClienteRepository clienteRepository) {
        this.eventoRepository = eventoRepository;
        this.eventoInscricaoRepository = eventoInscricaoRepository;
        this.logAlteracaoEventoRepository = logAlteracaoEventoRepository;
        this.clienteRepository = clienteRepository;
    }

    public List<EventoDTO> listarTodos(String nome, String categoria) {
        List<EventoModel> eventos;

        if (nome != null && !nome.isBlank()) {
            eventos = eventoRepository.findByNomeContainingIgnoreCase(nome);
        } else if (categoria != null && !categoria.isBlank()) {
            eventos = eventoRepository.findByCategoria(categoria);
        } else {
            eventos = eventoRepository.findAll();
        }

        return eventos.stream()
                .map(EventoDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public EventoDTO buscarPorId(Long id) {
        EventoModel e = eventoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento não encontrado: id=" + id));
        return EventoDTO.fromEntity(e);
    }

    public EventoDTO criarEvento(EventoDTO dto) {
        // status inicial RASCUNHO independentemente do que vier no DTO
        EventoModel novo = dto.toEntity();
        novo.setId(null);
        novo.setStatus(StatusEvento.RASCUNHO);

        validarDatas(novo);

        EventoModel salvo = eventoRepository.save(novo);
        return EventoDTO.fromEntity(salvo);
    }

    public EventoDTO atualizarEvento(Long id, EventoDTO dto) {
        EventoModel existente = eventoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento não encontrado: id=" + id));

        // atualiza campos editáveis
        existente.setNome(dto.getNome());
        existente.setCategoria(dto.getCategoria());
        existente.setDescricao(dto.getDescricao());
        existente.setLocal(dto.getLocal());
        existente.setDataHoraInicio(dto.getDataHoraInicio());
        existente.setDataHoraFim(dto.getDataHoraFim());
        existente.setCapacidade(dto.getCapacidade());
        existente.setPrecoInscricao(dto.getPrecoInscricao());
        existente.setImagemUrl(dto.getImagemUrl());
        existente.setOrganizador(dto.getOrganizador());

        // status pode ser alterado pelo admin (mantemos se vier null)
        if (dto.getStatus() != null) {
            existente.setStatus(dto.getStatus());
        }

        validarDatas(existente);

        EventoModel atualizado = eventoRepository.save(existente);
        return EventoDTO.fromEntity(atualizado);
    }

    public void deletarEvento(Long id) {
        EventoModel existente = eventoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento não encontrado: id=" + id));
        eventoRepository.delete(existente);
    }

    // --- Regras básicas de consistência ---
    private void validarDatas(EventoModel e) {
        if (Objects.isNull(e.getDataHoraInicio()) || Objects.isNull(e.getDataHoraFim())) {
            throw new IllegalArgumentException("Datas de início e fim são obrigatórias.");
        }
        if (e.getDataHoraFim().isBefore(e.getDataHoraInicio())) {
            throw new IllegalArgumentException("dataHoraFim não pode ser anterior a dataHoraInicio.");
        }
    }

    public EventoDTO atualizarStatus(Long id, String novoStatusStr) {
        if (novoStatusStr == null || novoStatusStr.isBlank()) {
            throw new IllegalArgumentException("O novo status não pode ser nulo ou vazio.");
        }

        StatusEvento novoStatus;
        try {
            novoStatus = StatusEvento.valueOf(novoStatusStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Status inválido. Valores aceitos: RASCUNHO, PUBLICADO, CONCLUIDO, CANCELADO.");
        }

        EventoModel evento = eventoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Evento não encontrado: id=" + id));

        evento.setStatus(novoStatus);

        EventoModel atualizado = eventoRepository.save(evento);
        return EventoDTO.fromEntity(atualizado);
    }

    public List<DashboardKpiDTO> getDashboardKpis() {
        List<DashboardKpiDTO> kpis = new ArrayList<>();

        long eventosAtivos = eventoRepository.countByStatus(StatusEvento.PUBLICADO);
        long totalInscricoes = eventoInscricaoRepository.count();

        kpis.add(new DashboardKpiDTO(
                "Eventos Ativos",
                String.valueOf(eventosAtivos),
                0.0));

        kpis.add(new DashboardKpiDTO(
                "Participantes Inscritos",
                String.valueOf(totalInscricoes),
                0.0));

        return kpis;
    }

    public List<LogAlteracaoDTO> getHistoricoAlteracoes(Long eventoId) {
        // Valida existência do evento (opcional mas recomendado)
        eventoRepository.findById(eventoId)
                .orElseThrow(() -> new ResourceNotFoundException("Evento não encontrado: id=" + eventoId));

        return logAlteracaoEventoRepository
                .findByEventoIdOrderByDataAlteracaoDesc(eventoId)
                .stream()
                .map(l -> new LogAlteracaoDTO(l.getUsuarioResponsavel(), l.getDataAlteracao(), l.getDescricao()))
                .collect(Collectors.toList());
    }

    public List<EventoDTO> listarEventosPublicos(String nome, LocalDate data) {

        Specification<EventoModel> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // condição base 1: evento deve estar publicado
            predicates.add(cb.equal(root.get("status"), StatusEvento.PUBLICADO));

            // condição base 2: deve ser um evento futuro
            predicates.add(cb.greaterThan(root.get("dataHoraInicio"), ZonedDateTime.now()));

            // filtro por nome (opcional)
            if (nome != null && !nome.isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("nome")), "%" + nome.toLowerCase() + "%"));
            }

            // filtro por data específica (opcional)
            if (data != null) {
                ZonedDateTime inicioDoDia = data.atStartOfDay(ZoneId.systemDefault());
                ZonedDateTime fimDoDia = inicioDoDia.plusDays(1);
                predicates.add(cb.between(root.get("dataHoraInicio"), inicioDoDia, fimDoDia));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        List<EventoModel> eventos = eventoRepository.findAll(spec);

        // mapeia para DTO (assumindo que EventoDTO possui construtor que aceita
        // EventoModel)
        return eventos.stream()
                .map(EventoDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional
    public EventoInscricaoDTO realizarInscricao(Long eventoId, String emailUsuarioLogado) {

        // Buscar cliente pelo email
        Cliente cliente = clienteRepository.findByEmail(emailUsuarioLogado)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado."));

        // Buscar evento
        EventoModel evento = eventoRepository.findById(eventoId)
                .orElseThrow(() -> new ResourceNotFoundException("Evento não encontrado."));

        // Validar status do evento
        if (!StatusEvento.PUBLICADO.equals(evento.getStatus())) {
            throw new BusinessException("Este evento não está aberto para inscrições.");
        }

        // Validar data (não pode ser no passado)
        if (evento.getDataHoraInicio().isBefore(ZonedDateTime.now())) {
            throw new BusinessException("Este evento já ocorreu.");
        }

        // Verificar duplicidade de inscrição
        if (eventoInscricaoRepository.existsByEventoIdAndClienteId(eventoId, cliente.getId())) {
            throw new BusinessException("Você já está inscrito neste evento.");
        }

        // Verificar capacidade
        long totalInscritos = eventoInscricaoRepository.countByEventoId(eventoId);
        if (evento.getCapacidade() != null && totalInscritos >= evento.getCapacidade()) {
            throw new BusinessException("Vagas esgotadas para este evento.");
        }

        // Criar e salvar inscrição
        EventoInscricaoModel inscricao = new EventoInscricaoModel();
        inscricao.setEvento(evento);
        inscricao.setCliente(cliente);
        inscricao.setDataInscricao(ZonedDateTime.now());

        EventoInscricaoModel saved = eventoInscricaoRepository.save(inscricao);

        // Retornar DTO
        return new EventoInscricaoDTO(
                saved.getId(),
                evento.getNome(),
                saved.getDataInscricao());
    }
}
