package com.duzepesqueiro.domain.administrativo.service;

import com.duzepesqueiro.domain.administrativo.dto.*;
import com.duzepesqueiro.domain.administrativo.repository.ItemEstoqueRepository;
import com.duzepesqueiro.application.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.text.NumberFormat;

import com.duzepesqueiro.domain.administrativo.model.ItemEstoque;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class EstoqueService {

    private final ItemEstoqueRepository itemEstoqueRepository;

    public EstoqueService(ItemEstoqueRepository itemEstoqueRepository) {
        this.itemEstoqueRepository = itemEstoqueRepository;
    }

    private String calcularStatusEstoque(ItemEstoque item) {
        int atual = item.getEstoque().getQuantidadeAtual();
        int minimo = item.getEstoque().getLimiteMinimo();

        if (atual == 0)
            return "CRITICAL";
        if (atual <= minimo)
            return "LOW";
        return "GOOD";
    }

    public List<ItemEstoqueDTO> listarTodos(String searchTerm, String category) {
        List<ItemEstoque> itens;

        if (searchTerm != null && !searchTerm.isBlank()) {
            itens = itemEstoqueRepository.findByNomeContainingIgnoreCase(searchTerm);
        } else {
            itens = itemEstoqueRepository.findAll();
        }

        return itens.stream()
                .filter(item -> category == null || item.getCategoria().equalsIgnoreCase(category))
                .map(item -> {
                    ItemEstoqueDTO dto = ItemEstoqueDTO.fromEntity(item);
                    dto.setStatus(calcularStatusEstoque(item));
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public ItemEstoqueDTO buscarPorId(Long id) {
        ItemEstoque item = itemEstoqueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item não encontrado com ID: " + id));
        ItemEstoqueDTO dto = ItemEstoqueDTO.fromEntity(item);
        dto.setStatus(calcularStatusEstoque(item));
        return dto;
    }

    public ItemEstoqueDTO criarItem(ItemEstoqueCreateDTO createDTO) {
        ItemEstoque item = createDTO.toEntity();
        ItemEstoque salvo = itemEstoqueRepository.save(item);
        return ItemEstoqueDTO.fromEntity(salvo);
    }

    public ItemEstoqueDTO atualizarItem(Long id, ItemEstoqueUpdateDTO updateDTO) {
        ItemEstoque item = itemEstoqueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item não encontrado com ID: " + id));

        updateDTO.applyUpdates(item);
        ItemEstoque atualizado = itemEstoqueRepository.save(item);
        return ItemEstoqueDTO.fromEntity(atualizado);
    }

    public void deletarItem(Long id) {
        ItemEstoque item = itemEstoqueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item não encontrado com ID: " + id));
        itemEstoqueRepository.delete(item);
    }

    public List<DashboardKpiDTO> getDashboardKpis() {
        List<DashboardKpiDTO> list = new ArrayList<>();

        // KPI 1: Valor total do inventário
        BigDecimal totalValue = itemEstoqueRepository.getTotalInventoryValue();
        if (totalValue == null)
            totalValue = BigDecimal.ZERO;

        NumberFormat brl = NumberFormat.getCurrencyInstance(Locale.of("pt", "BR"));
        String totalValueFormatted = brl.format(totalValue);

        list.add(new DashboardKpiDTO(
                "Total Inventory Value",
                totalValueFormatted,
                null // change pode ser calculado depois (ex: vs. semana passada)
        ));

        // KPI 2: Itens com estoque baixo
        Long lowStock = itemEstoqueRepository.countLowStockItems();
        list.add(new DashboardKpiDTO(
                "Low Stock Items",
                String.valueOf(lowStock != null ? lowStock : 0),
                null));

        return list;
    }

    public List<HeatmapItemDTO> getInventoryHeatmap() {
        List<HeatmapItemDTO> data = itemEstoqueRepository.getHeatmapData();

        for (HeatmapItemDTO dto : data) {
            long total = dto.getTotalItems() != null ? dto.getTotalItems() : 0L;
            long below = dto.getItemsBelowThreshold() != null ? dto.getItemsBelowThreshold() : 0L;

            if (total > 0 && below == total) {
                dto.setStatus("CRITICAL");
            } else if (below > 0) {
                dto.setStatus("LOW");
            } else {
                dto.setStatus("GOOD");
            }
        }

        return data;
    }

    public List<SugestaoReposicaoDTO> getSugestoesReposicao() {
        List<ItemEstoque> itens = itemEstoqueRepository.findItensParaReposicao();

        return itens.stream().map(item -> new SugestaoReposicaoDTO(
                item.getId(),
                item.getSku(),
                item.getNome(),
                item.getFornecedor(),
                item.getEstoque() != null ? item.getEstoque().getQuantidadeAtual() : null,
                item.getEstoque() != null ? item.getEstoque().getLimiteMinimo() : null,
                item.getPreco() != null ? item.getPreco().getCusto() : null)).collect(Collectors.toList());
    }
}
