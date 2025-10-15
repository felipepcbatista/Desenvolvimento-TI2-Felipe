package com.duzepesqueiro.domain.vendas.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

import com.duzepesqueiro.domain.vendas.model.*;
import com.duzepesqueiro.domain.vendas.dto.*;
import com.duzepesqueiro.domain.vendas.repository.*;
import com.duzepesqueiro.application.exception.*;

@Service
public class SaleService {

    private final SaleItemRepository itemRepo;
    private final SaleRepository saleRepo;

    public SaleService(SaleItemRepository itemRepo, SaleRepository saleRepo) {
        this.itemRepo = itemRepo;
        this.saleRepo = saleRepo;
    }

    public List<SaleItemDTO> listAllItems() {
        return itemRepo.findAll().stream().map(SaleItemDTO::fromEntity).collect(Collectors.toList());
    }

    public SaleItemDTO getItem(Long id) {
        SaleItem item = itemRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sale item not found"));
        return SaleItemDTO.fromEntity(item);
    }

    @Transactional
    public SaleDTO createSale(CreateSaleRequest req) {
        SaleItem item = itemRepo.findById(req.getSaleItemId())
                .orElseThrow(() -> new ResourceNotFoundException("Item not found"));

        if (req.getQuantity() <= 0) {
            throw new BusinessException("Quantidade inválida");
        }
        if (item.getStock() < req.getQuantity()) {
            throw new BusinessException("Estoque insuficiente");
        }

        item.setStock(item.getStock() - req.getQuantity());
        itemRepo.save(item);

        double total = item.getPrice() * req.getQuantity();

        Sale sale = new Sale();
        sale.setSaleItemId(item.getId());
        sale.setBuyerName(req.getBuyerName());
        sale.setQuantity(req.getQuantity());
        sale.setTotalPrice(total);
        saleRepo.save(sale);

        SaleDTO dto = new SaleDTO();
        dto.setId(sale.getId());
        dto.setSaleItemId(sale.getSaleItemId());
        dto.setBuyerName(sale.getBuyerName());
        dto.setQuantity(sale.getQuantity());
        dto.setTotalPrice(sale.getTotalPrice());
        dto.setCreatedAt(sale.getCreatedAt());
        return dto;
    }

    public List<SaleDTO> listAllSales() {
        return saleRepo.findAll().stream().map(s -> {
            SaleDTO dto = new SaleDTO();
            dto.setId(s.getId());
            dto.setSaleItemId(s.getSaleItemId());
            dto.setBuyerName(s.getBuyerName());
            dto.setQuantity(s.getQuantity());
            dto.setTotalPrice(s.getTotalPrice());
            dto.setCreatedAt(s.getCreatedAt());
            return dto;
        }).collect(Collectors.toList());
    }

    public SaleItemDTO createItem(SaleItem item) {
        return SaleItemDTO.fromEntity(itemRepo.save(item));
    }

    public SaleItemDTO updateItem(Long id, SaleItem update) {
        SaleItem item = itemRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found"));
        item.setName(update.getName());
        item.setDescription(update.getDescription());
        item.setPrice(update.getPrice());
        item.setStock(update.getStock());
        item.setImage(update.getImage());
        return SaleItemDTO.fromEntity(itemRepo.save(item));
    }
}
