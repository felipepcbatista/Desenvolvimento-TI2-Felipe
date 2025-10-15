package com.duzepesqueiro.domain.aluguel.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.temporal.ChronoUnit;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import com.duzepesqueiro.domain.aluguel.dto.*;
import com.duzepesqueiro.domain.aluguel.model.*;
import com.duzepesqueiro.domain.aluguel.repository.*;
import com.duzepesqueiro.application.exception.*;

@Service
public class RentalService {

    private final RentalItemRepository itemRepo;
    private final RentalRepository rentalRepo;

    public RentalService(RentalItemRepository itemRepo, RentalRepository rentalRepo) {
        this.itemRepo = itemRepo;
        this.rentalRepo = rentalRepo;
    }

    public List<RentalItemDTO> listAllItems() {
        return itemRepo.findAll().stream()
                .map(RentalItemDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public RentalItemDTO getItem(Long id) {
        RentalItem item = itemRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rental item not found"));
        return RentalItemDTO.fromEntity(item);
    }

    @Transactional
    public RentalDTO createRental(CreateRentalRequest req) {
        RentalItem item = itemRepo.findById(req.getRentalItemId())
                .orElseThrow(() -> new ResourceNotFoundException("Rental item not found"));

        if (req.getQuantity() == null || req.getQuantity() <= 0) {
            throw new BusinessException("Quantidade inválida");
        }

        if (item.getAvailable() == null || item.getAvailable() < req.getQuantity()) {
            throw new BusinessException("Quantidade solicitada maior que disponível");
        }

        LocalDate start = req.getStartDate();
        LocalDate end = req.getEndDate();
        if (start == null || end == null) {
            throw new BusinessException("Datas inválidas");
        }
        if (end.isBefore(start)) {
            throw new BusinessException("Data de término anterior à data de início");
        }

        // checar conflito de datas
        for (LocalDate d = start; !d.isAfter(end); d = d.plusDays(1)) {
            if (item.getUnavailableDates() != null && item.getUnavailableDates().contains(d)) {
                throw new BusinessException("Item indisponível na data: " + d);
            }
        }

        // calcular preço (ajuste conforme regra de negócio real)
        long days = ChronoUnit.DAYS.between(start, end) + 1;
        Double pricePerHour = item.getHourlyPrice() != null ? item.getHourlyPrice() : 0.0;
        double totalPrice = pricePerHour * 24 * days * req.getQuantity();

        // ajustar disponibilidade
        item.setAvailable(item.getAvailable() - req.getQuantity());

        // adicionar as datas ao unavailableDates (armazenando LocalDate)
        if (item.getUnavailableDates() == null) {
            item.setUnavailableDates(new java.util.ArrayList<>());
        }
        for (LocalDate d = start; !d.isAfter(end); d = d.plusDays(1)) {
            item.getUnavailableDates().add(d);
        }

        itemRepo.save(item);

        Rental rental = new Rental();
        rental.setRentalItemId(item.getId());
        rental.setRenterName(req.getRenterName());
        rental.setQuantity(req.getQuantity());
        rental.setStartDate(start);
        rental.setEndDate(end);
        rental.setTotalPrice(totalPrice);

        rental = rentalRepo.save(rental);

        RentalDTO dto = new RentalDTO();
        dto.setId(rental.getId());
        dto.setRentalItemId(rental.getRentalItemId());
        dto.setRenterName(rental.getRenterName());
        dto.setQuantity(rental.getQuantity());
        dto.setStartDate(rental.getStartDate());
        dto.setEndDate(rental.getEndDate());
        dto.setTotalPrice(rental.getTotalPrice());
        dto.setCreatedAt(rental.getCreatedAt());
        return dto;
    }

    public List<RentalDTO> listAllRentals() {
        return rentalRepo.findAll().stream().map(r -> {
            RentalDTO dto = new RentalDTO();
            dto.setId(r.getId());
            dto.setRentalItemId(r.getRentalItemId());
            dto.setRenterName(r.getRenterName());
            dto.setQuantity(r.getQuantity());
            dto.setStartDate(r.getStartDate());
            dto.setEndDate(r.getEndDate());
            dto.setTotalPrice(r.getTotalPrice());
            dto.setCreatedAt(r.getCreatedAt());
            return dto;
        }).collect(Collectors.toList());
    }

    // admin create/update item
    public RentalItemDTO createItem(RentalItem item) {
        RentalItem saved = itemRepo.save(item);
        return RentalItemDTO.fromEntity(saved);
    }

    public RentalItemDTO updateItem(Long id, RentalItem updated) {
        RentalItem item = itemRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rental item not found"));
        item.setName(updated.getName());
        item.setDescription(updated.getDescription());
        item.setHourlyPrice(updated.getHourlyPrice());
        item.setAvailable(updated.getAvailable());
        item.setImage(updated.getImage());
        item.setFullDescription(updated.getFullDescription());
        // não sobrescrever unavailableDates por padrão
        RentalItem saved = itemRepo.save(item);
        return RentalItemDTO.fromEntity(saved);
    }
}
