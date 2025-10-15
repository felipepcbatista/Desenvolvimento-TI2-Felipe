package com.duzepesqueiro.domain.administrativo.controller;

import com.duzepesqueiro.domain.administrativo.dto.*;
import com.duzepesqueiro.domain.administrativo.service.EstoqueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/estoque")
public class EstoqueController {

    private final EstoqueService estoqueService;

    public EstoqueController(EstoqueService estoqueService) {
        this.estoqueService = estoqueService;
    }

    @GetMapping
    public ResponseEntity<List<ItemEstoqueDTO>> listarTodos(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category) {
        return ResponseEntity.ok(estoqueService.listarTodos(search, category));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemEstoqueDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(estoqueService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ItemEstoqueDTO> criarItem(@RequestBody ItemEstoqueCreateDTO dto) {
        ItemEstoqueDTO criado = estoqueService.criarItem(dto);
        return ResponseEntity.status(201).body(criado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemEstoqueDTO> atualizarItem(
            @PathVariable Long id,
            @RequestBody ItemEstoqueUpdateDTO dto) {
        return ResponseEntity.ok(estoqueService.atualizarItem(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarItem(@PathVariable Long id) {
        estoqueService.deletarItem(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/dashboard/kpis")
    public ResponseEntity<List<DashboardKpiDTO>> getDashboardKpis() {
        return ResponseEntity.ok(estoqueService.getDashboardKpis());
    }

    @GetMapping("/dashboard/heatmap")
    public ResponseEntity<List<HeatmapItemDTO>> getDashboardHeatmap() {
        return ResponseEntity.ok(estoqueService.getInventoryHeatmap());
    }

    @GetMapping("/sugestoes-reposicao")
    public ResponseEntity<List<SugestaoReposicaoDTO>> getSugestoesReposicao() {
        List<SugestaoReposicaoDTO> sugestoes = estoqueService.getSugestoesReposicao();
        return ResponseEntity.ok(sugestoes);
    }
}
