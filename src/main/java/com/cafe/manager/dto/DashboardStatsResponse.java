package com.cafe.manager.dto;

import java.math.BigDecimal;

public class DashboardStatsResponse {

    private BigDecimal todayRevenue;
    private long todayPaidOrders;
    private long totalProducts;
    private long totalEmployees;

    public BigDecimal getTodayRevenue() {
        return todayRevenue;
    }

    public void setTodayRevenue(BigDecimal todayRevenue) {
        this.todayRevenue = todayRevenue;
    }

    public long getTodayPaidOrders() {
        return todayPaidOrders;
    }

    public void setTodayPaidOrders(long todayPaidOrders) {
        this.todayPaidOrders = todayPaidOrders;
    }

    public long getTotalProducts() {
        return totalProducts;
    }

    public void setTotalProducts(long totalProducts) {
        this.totalProducts = totalProducts;
    }

    public long getTotalEmployees() {
        return totalEmployees;
    }

    public void setTotalEmployees(long totalEmployees) {
        this.totalEmployees = totalEmployees;
    }
}
