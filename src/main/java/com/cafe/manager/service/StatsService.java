package com.cafe.manager.service;

import com.cafe.manager.dto.DashboardStatsResponse;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface StatsService {

    DashboardStatsResponse getDashboardStats();

    List<Map<String, Object>> getTopProducts(LocalDate from, LocalDate to);
}
