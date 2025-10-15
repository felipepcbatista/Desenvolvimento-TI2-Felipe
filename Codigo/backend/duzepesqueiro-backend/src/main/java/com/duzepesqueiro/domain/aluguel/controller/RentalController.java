package com.duzepesqueiro.domain.aluguel.controller;

import com.duzepesqueiro.domain.aluguel.dto.CreateRentalRequest;
import com.duzepesqueiro.domain.aluguel.dto.FinalizarRentalRequest;
import com.duzepesqueiro.domain.aluguel.dto.RentalDTO;
import com.duzepesqueiro.domain.aluguel.service.RentalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.duzepesqueiro.domain.administrativo.dto.DashboardKpiDTO;
import com.duzepesqueiro.domain.aluguel.dto.TimelineRentalDTO;

import java.util.List;

@RestController
@RequestMapping("/api/admin/alugueis")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @PostMapping
    public ResponseEntity<RentalDTO> iniciar(@RequestBody CreateRentalRequest request) {
        RentalDTO dto = rentalService.iniciarAluguel(request);
        return ResponseEntity.status(201).body(dto);
    }

    @PatchMapping("/{id}/finalizar")
    public ResponseEntity<RentalDTO> finalizar(@PathVariable Long id,
            @RequestBody FinalizarRentalRequest request) {
        RentalDTO dto = rentalService.finalizarAluguel(id, request);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/historico")
    public ResponseEntity<List<RentalDTO>> historico(@RequestParam(required = false) String status) {
        return ResponseEntity.ok(rentalService.getHistorico(status));
    }

    @GetMapping("/dashboard/kpis")
    public ResponseEntity<List<DashboardKpiDTO>> getDashboardKpis() {
        return ResponseEntity.ok(rentalService.getDashboardKpis());
    }

    @GetMapping("/dashboard/timeline")
    public ResponseEntity<List<TimelineRentalDTO>> getTimelineDeAlugueis() {
        return ResponseEntity.ok(rentalService.getTimelineDeAlugueis());
    }
}
