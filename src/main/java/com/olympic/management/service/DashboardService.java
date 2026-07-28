package com.olympic.management.service;

import com.olympic.management.dto.CountryRankingResponse;
import com.olympic.management.dto.DashboardStatsResponse;

import java.util.List;

public interface DashboardService {

    DashboardStatsResponse getStats();

    List<CountryRankingResponse> getRanking();
}