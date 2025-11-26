package com.cafe.manager.controller;

import com.cafe.manager.dto.DashboardStatsResponse;
import com.cafe.manager.service.StatsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    private final StatsService statsService;

    public StatsController(StatsService statsService) {
        this.statsService = statsService;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardStatsResponse> dashboard() {
        return ResponseEntity.ok(statsService.getDashboardStats());
    }

    @GetMapping("/top-products")
    public ResponseEntity<List<Map<String, Object>>> topProducts(
            @RequestParam("from") String from,
            @RequestParam("to") String to
    ) {
        LocalDate f = LocalDate.parse(from);
        LocalDate t = LocalDate.parse(to);
        return ResponseEntity.ok(statsService.getTopProducts(f, t));
    }
}
