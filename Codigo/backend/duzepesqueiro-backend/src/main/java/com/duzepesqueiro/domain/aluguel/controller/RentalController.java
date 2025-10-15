// Controla endpoints relacionados ao estoque
package com.duzepesqueiro.domain.aluguel.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

import com.duzepesqueiro.domain.aluguel.dto.*;
import com.duzepesqueiro.domain.aluguel.model.RentalItem;
import com.duzepesqueiro.domain.aluguel.service.RentalService;

@RestController
@RequestMapping("/api")
public class RentalController {

    private final RentalService service;

    public RentalController(RentalService service) { this.service = service; }

    // Public / User endpoints
    @GetMapping("/user/alugueis")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<List<RentalItemDTO>> listAvailable() {
        return ResponseEntity.ok(service.listAllItems());
    }

    @GetMapping("/user/alugueis/{id}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<RentalItemDTO> getItem(@PathVariable Long id) {
        return ResponseEntity.ok(service.getItem(id));
    }

    @PostMapping("/user/alugueis/rent")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<RentalDTO> rent(@RequestBody CreateRentalRequest req) {
        return ResponseEntity.ok(service.createRental(req));
    }

    // Admin endpoints
    @PostMapping("/admin/alugueis")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RentalItemDTO> createItem(@RequestBody RentalItem item) {
        return ResponseEntity.ok(service.createItem(item));
    }

    @PutMapping("/admin/alugueis/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RentalItemDTO> updateItem(@PathVariable Long id, @RequestBody RentalItem item) {
        return ResponseEntity.ok(service.updateItem(id, item));
    }

    @GetMapping("/admin/alugueis/rentals")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<RentalDTO>> listRentals() {
        return ResponseEntity.ok(service.listAllRentals());
    }
}
