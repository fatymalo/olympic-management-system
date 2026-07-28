package com.olympic.management.controller;

import com.olympic.management.dto.CountryRankingResponse;
import com.olympic.management.dto.DashboardStatsResponse;
import com.olympic.management.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/stats")
    public DashboardStatsResponse getStats() {
        return dashboardService.getStats();
    }

    @GetMapping("/ranking")
    public List<CountryRankingResponse> getRanking() {
        return dashboardService.getRanking();
    }
}