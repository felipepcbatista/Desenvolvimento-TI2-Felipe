package com.duzepesqueiro.domain.overview.controller;

import com.duzepesqueiro.domain.overview.dto.CategoryPerformanceDTO;
import com.duzepesqueiro.domain.overview.service.OverviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.ZonedDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/admin/overview")
public class OverviewController {

    private final OverviewService overviewService;

    public OverviewController(OverviewService overviewService) {
        this.overviewService = overviewService;
    }

    @GetMapping("/category-performance")
    public ResponseEntity<List<CategoryPerformanceDTO>> getCategoryPerformance(
            @RequestParam ZonedDateTime inicio,
            @RequestParam ZonedDateTime fim) {
        return ResponseEntity.ok(overviewService.getCategoryPerformance(inicio, fim));
    }
}
