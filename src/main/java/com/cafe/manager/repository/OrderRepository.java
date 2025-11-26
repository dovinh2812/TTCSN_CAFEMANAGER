package com.cafe.manager.repository;

import com.cafe.manager.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    Order findTopByOrderByIdDesc();

    List<Order> findByStatus(String status);

    List<Order> findByCreatedAtBetween(LocalDateTime from, LocalDateTime to);

    @Query("select coalesce(sum(o.totalAmount),0) from Order o where o.status = 'PAID' and o.createdAt between :from and :to")
    BigDecimal sumRevenueBetween(LocalDateTime from, LocalDateTime to);

    @Query("select count(o) from Order o where o.status = 'PAID' and o.createdAt between :from and :to")
    long countPaidBetween(LocalDateTime from, LocalDateTime to);
}
