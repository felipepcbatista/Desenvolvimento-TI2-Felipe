package com.duzepesqueiro.domain.cliente.controller;

import com.duzepesqueiro.domain.aluguel.dto.RentalDTO;
import com.duzepesqueiro.domain.cliente.dto.AluguelVitrineDTO;
import com.duzepesqueiro.domain.cliente.dto.HorarioOcupadoDTO;
import com.duzepesqueiro.domain.cliente.dto.ProdutoVitrineDTO;
import com.duzepesqueiro.domain.cliente.dto.ReservaAluguelRequestDTO;
import com.duzepesqueiro.domain.cliente.service.LojaService;

import jakarta.validation.Valid;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/loja")
public class LojaController {

    private final LojaService lojaService;

    public LojaController(LojaService lojaService) {
        this.lojaService = lojaService;
    }

    @GetMapping("/produtos-venda")
    public ResponseEntity<List<ProdutoVitrineDTO>> listarProdutos(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice) {
        List<ProdutoVitrineDTO> produtos = lojaService.listarProdutosParaVenda(nome, categoria, minPrice, maxPrice);
        return ResponseEntity.ok(produtos);
    }

    @GetMapping("/equipamentos-aluguel")
    public ResponseEntity<List<AluguelVitrineDTO>> listarEquipamentosAluguel(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice) {
        List<AluguelVitrineDTO> equipamentos = lojaService.listarEquipamentosParaAluguel(nome, categoria, minPrice,
                maxPrice);
        return ResponseEntity.ok(equipamentos);
    }

    @GetMapping("/equipamentos-aluguel/{id}/disponibilidade")
    public ResponseEntity<List<HorarioOcupadoDTO>> verificarDisponibilidade(
            @PathVariable("id") Long itemEstoqueId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        return ResponseEntity.ok(lojaService.verificarDisponibilidade(itemEstoqueId, data));
    }

    @PostMapping("/reservas-aluguel")
    public ResponseEntity<RentalDTO> confirmarReserva(@Valid @RequestBody ReservaAluguelRequestDTO request,
            Principal principal) {
        RentalDTO dto = lojaService.confirmarReserva(request, principal.getName());
        return ResponseEntity.status(201).body(dto);
    }
}
