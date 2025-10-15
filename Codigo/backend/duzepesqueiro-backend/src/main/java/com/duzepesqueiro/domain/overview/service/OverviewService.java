package com.duzepesqueiro.domain.overview.service;

import com.duzepesqueiro.domain.aluguel.repository.RentalRepository;
import com.duzepesqueiro.domain.overview.dto.CategoryPerformanceDTO;
import com.duzepesqueiro.domain.overview.dto.ReceitaPorCategoriaDTO;
import com.duzepesqueiro.domain.vendas.repository.SaleItemRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.ZonedDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class OverviewService {

    private final SaleItemRepository saleItemRepository;
    private final RentalRepository rentalRepository;

    public OverviewService(SaleItemRepository saleItemRepository,
            RentalRepository rentalRepository) {
        this.saleItemRepository = saleItemRepository;
        this.rentalRepository = rentalRepository;
    }

    public List<CategoryPerformanceDTO> getCategoryPerformance(ZonedDateTime inicio, ZonedDateTime fim) {
        // 1) Buscar dados
        List<ReceitaPorCategoriaDTO> vendas = saleItemRepository.findSalesRevenueByCategory(inicio, fim);
        List<ReceitaPorCategoriaDTO> alugueis = rentalRepository.findRentalRevenueByCategory(inicio, fim);

        // 2) Agregar por categoria
        Map<String, BigDecimal> receitaPorCategoria = new HashMap<>();

        for (ReceitaPorCategoriaDTO v : vendas) {
            String cat = v.getCategoria() != null ? v.getCategoria() : "Sem Categoria";
            receitaPorCategoria.merge(cat, v.getReceita() != null ? v.getReceita() : BigDecimal.ZERO, BigDecimal::add);
        }

        for (ReceitaPorCategoriaDTO a : alugueis) {
            String cat = a.getCategoria() != null ? a.getCategoria() : "Sem Categoria";
            receitaPorCategoria.merge(cat, a.getReceita() != null ? a.getReceita() : BigDecimal.ZERO, BigDecimal::add);
        }

        // 3) Totais e percentuais
        BigDecimal grandTotal = receitaPorCategoria.values().stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<CategoryPerformanceDTO> out = receitaPorCategoria.entrySet().stream()
                .map(e -> {
                    BigDecimal total = e.getValue();
                    double pct = (grandTotal.compareTo(BigDecimal.ZERO) == 0)
                            ? 0.0
                            : total.divide(grandTotal, 6, RoundingMode.HALF_UP)
                                    .multiply(BigDecimal.valueOf(100))
                                    .doubleValue();
                    return new CategoryPerformanceDTO(e.getKey(), total, pct);
                })
                // 4) Ordenar por totalRevenue desc
                .sorted(Comparator.comparing(CategoryPerformanceDTO::getTotalRevenue).reversed())
                .collect(Collectors.toList());

        return out;
    }
}
