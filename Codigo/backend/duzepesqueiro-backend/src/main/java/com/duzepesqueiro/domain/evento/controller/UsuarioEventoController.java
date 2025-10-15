package com.duzepesqueiro.domain.evento.controller;

import com.duzepesqueiro.domain.evento.dto.EventoInscricaoDTO;
import com.duzepesqueiro.domain.evento.service.EventoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/eventos")
public class UsuarioEventoController {

    private final EventoService eventoService;

    public UsuarioEventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @PostMapping("/{id}/inscrever")
    public ResponseEntity<EventoInscricaoDTO> inscreverEmEvento(
            @PathVariable Long id,
            Principal principal) {
        EventoInscricaoDTO dto = eventoService.realizarInscricao(id, principal.getName());
        return ResponseEntity.status(201).body(dto);
    }
}
