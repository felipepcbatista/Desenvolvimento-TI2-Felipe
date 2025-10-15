package com.duzepesqueiro.domain.evento.controller;

import com.duzepesqueiro.domain.evento.dto.EventoDTO;
import com.duzepesqueiro.domain.evento.service.EventoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.duzepesqueiro.domain.evento.dto.AtualizacaoStatusDTO;
import jakarta.validation.Valid;
import java.util.List;
import com.duzepesqueiro.domain.administrativo.dto.DashboardKpiDTO;
import com.duzepesqueiro.domain.evento.dto.LogAlteracaoDTO;

@RestController
@RequestMapping("/api/admin/eventos")
public class EventoController {

    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping
    public ResponseEntity<List<EventoDTO>> listar(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String categoria) {
        return ResponseEntity.ok(eventoService.listarTodos(nome, categoria));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventoDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(eventoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<EventoDTO> criar(@RequestBody EventoDTO dto) {
        EventoDTO criado = eventoService.criarEvento(dto);
        return ResponseEntity.status(201).body(criado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventoDTO> atualizar(@PathVariable Long id, @RequestBody EventoDTO dto) {
        return ResponseEntity.ok(eventoService.atualizarEvento(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        eventoService.deletarEvento(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<EventoDTO> atualizarStatusEvento(
            @PathVariable Long id,
            @Valid @RequestBody AtualizacaoStatusDTO statusDTO) {

        EventoDTO atualizado = eventoService.atualizarStatus(id, statusDTO.getNovoStatus());
        return ResponseEntity.ok(atualizado);
    }

    @GetMapping("/dashboard/kpis")
    public ResponseEntity<List<DashboardKpiDTO>> getDashboardKpis() {
        List<DashboardKpiDTO> kpis = eventoService.getDashboardKpis();
        return ResponseEntity.ok(kpis);
    }

    @GetMapping("/{id}/historico")
    public ResponseEntity<List<LogAlteracaoDTO>> getHistorico(@PathVariable Long id) {
        return ResponseEntity.ok(eventoService.getHistoricoAlteracoes(id));
    }
}
