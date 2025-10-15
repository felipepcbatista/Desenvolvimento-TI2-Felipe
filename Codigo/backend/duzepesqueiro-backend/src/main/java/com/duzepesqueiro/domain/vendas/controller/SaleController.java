package com.duzepesqueiro.domain.vendas.controller;

import com.duzepesqueiro.domain.vendas.dto.CreateSaleRequest;
import com.duzepesqueiro.domain.vendas.dto.SaleDTO;
import com.duzepesqueiro.domain.vendas.service.SaleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.duzepesqueiro.domain.administrativo.dto.DashboardKpiDTO;
import com.duzepesqueiro.domain.vendas.dto.TopProductDTO;
import com.duzepesqueiro.domain.vendas.dto.CustomerSegmentDTO;

import java.time.ZonedDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/admin/vendas")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    @PostMapping
    public ResponseEntity<SaleDTO> registrar(@RequestBody CreateSaleRequest request) {
        SaleDTO dto = saleService.registrarVenda(request);
        return ResponseEntity.status(201).body(dto);
    }

    @GetMapping("/analytics/kpis")
    public ResponseEntity<List<DashboardKpiDTO>> getSalesAnalyticsKpis(
            @RequestParam ZonedDateTime inicio,
            @RequestParam ZonedDateTime fim) {
        return ResponseEntity.ok(saleService.getSalesDashboardKpis(inicio, fim));
    }

    @GetMapping("/analytics/top-products")
    public ResponseEntity<List<TopProductDTO>> getTopProducts(
            @RequestParam ZonedDateTime inicio,
            @RequestParam ZonedDateTime fim,
            @RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(saleService.getTopSellingProducts(inicio, fim, limit));
    }

    @GetMapping("/analytics/customer-segments")
    public ResponseEntity<java.util.List<CustomerSegmentDTO>> getCustomerSegments(
            @RequestParam ZonedDateTime inicio,
            @RequestParam ZonedDateTime fim) {
        return ResponseEntity.ok(saleService.getCustomerAnalytics(inicio, fim));
    }
}
