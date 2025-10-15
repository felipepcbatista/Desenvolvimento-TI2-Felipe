package com.duzepesqueiro.domain.vendas.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

import com.duzepesqueiro.domain.vendas.dto.*;
import com.duzepesqueiro.domain.vendas.model.SaleItem;
import com.duzepesqueiro.domain.vendas.service.SaleService;

@RestController
@RequestMapping("/api")
public class SaleController {

    private final SaleService service;

    public SaleController(SaleService service) { this.service = service; }

    // User endpoints
    @GetMapping("/user/loja")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<List<SaleItemDTO>> listStoreItems() {
        return ResponseEntity.ok(service.listAllItems());
    }

    @GetMapping("/user/loja/{id}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<SaleItemDTO> getItem(@PathVariable Long id) {
        return ResponseEntity.ok(service.getItem(id));
    }

    @PostMapping("/user/loja/purchase")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<SaleDTO> purchase(@RequestBody CreateSaleRequest req) {
        return ResponseEntity.ok(service.createSale(req));
    }

    // Admin endpoints
    @PostMapping("/admin/vendas/items")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SaleItemDTO> createItem(@RequestBody SaleItem item) {
        return ResponseEntity.ok(service.createItem(item));
    }

    @PutMapping("/admin/vendas/items/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SaleItemDTO> updateItem(@PathVariable Long id, @RequestBody SaleItem item) {
        return ResponseEntity.ok(service.updateItem(id, item));
    }

    @GetMapping("/admin/vendas/sales")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<SaleDTO>> listSales() {
        return ResponseEntity.ok(service.listAllSales());
    }
}

