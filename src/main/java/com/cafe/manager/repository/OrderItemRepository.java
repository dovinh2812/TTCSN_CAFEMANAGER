package com.cafe.manager.repository;

import com.cafe.manager.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    @Query("select oi.product.name, sum(oi.quantity) " +
           "from OrderItem oi " +
           "where oi.order.status = 'PAID' and oi.order.createdAt between :from and :to " +
           "group by oi.product.name " +
           "order by sum(oi.quantity) desc")
    List<Object[]> findTopProducts(LocalDateTime from, LocalDateTime to);
}
