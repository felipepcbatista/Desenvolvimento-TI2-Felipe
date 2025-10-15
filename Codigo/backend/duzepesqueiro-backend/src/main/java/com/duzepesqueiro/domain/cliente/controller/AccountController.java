package com.duzepesqueiro.domain.cliente.controller;

import com.duzepesqueiro.domain.cliente.dto.MeuAluguelDTO;
import com.duzepesqueiro.domain.cliente.dto.MinhaCompraDTO;
import com.duzepesqueiro.domain.cliente.dto.MinhaInscricaoDTO;
import com.duzepesqueiro.domain.cliente.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/conta")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/meus-eventos")
    public ResponseEntity<List<MinhaInscricaoDTO>> meusEventos(Principal principal) {
        return ResponseEntity.ok(accountService.getMinhasInscricoes(principal.getName()));
    }

    @GetMapping("/meus-alugueis")
    public ResponseEntity<List<MeuAluguelDTO>> meusAlugueis(Principal principal) {
        return ResponseEntity.ok(accountService.getMeusAlugueis(principal.getName()));
    }

    @GetMapping("/minhas-compras")
    public ResponseEntity<List<MinhaCompraDTO>> minhasCompras(Principal principal) {
        return ResponseEntity.ok(accountService.getMinhasCompras(principal.getName()));
    }
}
