// Controla endpoints relacionados ao estoque
package com.duzepesqueiro.domain.evento.controller;

import java.util.List;

import com.duzepesqueiro.domain.evento.dto.EventoInscricaoDTO;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.duzepesqueiro.domain.evento.dto.EventoDTO;
import com.duzepesqueiro.domain.evento.service.EventoService;

@RestController
@RequestMapping("/api/eventos")
@CrossOrigin(origins = "*") // Permite requisições do frontend
public class EventoController {

    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    // --- Listar todos os eventos ---
    @GetMapping
    public List<EventoDTO> listarEventos() {
        return eventoService.listarTodos();
    }

    // --- Buscar evento por ID ---
    @GetMapping("/{id}")
    public EventoDTO buscarPorId(@PathVariable Long id) {
        return eventoService.buscarPorId(id);
    }

    // ------ Filtrar evento ------
    @GetMapping("/filtrar")
    public List<EventoDTO> filtrarEventos(
            @org.springframework.web.bind.annotation.RequestParam(required = false) String title,
            @org.springframework.web.bind.annotation.RequestParam(required = false) String date,
            @org.springframework.web.bind.annotation.RequestParam(required = false) String time,
            @org.springframework.web.bind.annotation.RequestParam(required = false) Integer capacity
    ) {
        return eventoService.filtrar(title, date, time, capacity);
    }

    // --- Criar novo evento ---
    @PostMapping
    public EventoDTO criarEvento(@RequestBody EventoDTO dto) {
        return eventoService.criar(dto);
    }

    @PostMapping("/{id}/inscrever")
    public String inscreverUsuario(
            @PathVariable Long id,
            @RequestBody EventoInscricaoDTO dto
    ) {
        return eventoService.inscreverUsuario(id, dto);
    }

    // --- Atualizar evento existente ---
    @PutMapping("/{id}")
    public EventoDTO atualizarEvento(@PathVariable Long id, @RequestBody EventoDTO dto) {
        return eventoService.atualizar(id, dto);
    }

    // --- Deletar evento ---
    @DeleteMapping("/{id}")
    public void deletarEvento(@PathVariable Long id) {
        eventoService.deletar(id);
    }
}
