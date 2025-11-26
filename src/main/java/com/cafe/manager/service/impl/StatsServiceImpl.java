package com.cafe.manager.service.impl;

import com.cafe.manager.dto.DashboardStatsResponse;
import com.cafe.manager.repository.EmployeeRepository;
import com.cafe.manager.repository.OrderItemRepository;
import com.cafe.manager.repository.OrderRepository;
import com.cafe.manager.repository.ProductRepository;
import com.cafe.manager.service.StatsService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class StatsServiceImpl implements StatsService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final EmployeeRepository employeeRepository;

    public StatsServiceImpl(OrderRepository orderRepository,
                            OrderItemRepository orderItemRepository,
                            ProductRepository productRepository,
                            EmployeeRepository employeeRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.productRepository = productRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public DashboardStatsResponse getDashboardStats() {
        LocalDate today = LocalDate.now();
        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = today.plusDays(1).atStartOfDay().minusSeconds(1);

        BigDecimal revenue = orderRepository.sumRevenueBetween(start, end);
        long count = orderRepository.countPaidBetween(start, end);
        long totalProducts = productRepository.count();
        long totalEmployees = employeeRepository.count();

        DashboardStatsResponse resp = new DashboardStatsResponse();
        resp.setTodayRevenue(revenue);
        resp.setTodayPaidOrders(count);
        resp.setTotalProducts(totalProducts);
        resp.setTotalEmployees(totalEmployees);
        return resp;
    }

    @Override
    public List<Map<String, Object>> getTopProducts(LocalDate from, LocalDate to) {
        LocalDateTime start = from.atStartOfDay();
        LocalDateTime end = to.plusDays(1).atStartOfDay().minusSeconds(1);
        List<Object[]> rows = orderItemRepository.findTopProducts(start, end);
        List<Map<String, Object>> result = new ArrayList<>();
        for (Object[] r : rows) {
            Map<String, Object> m = new HashMap<>();
            m.put("productName", r[0]);
            m.put("quantity", r[1]);
            result.add(m);
        }
        return result;
    }
}
