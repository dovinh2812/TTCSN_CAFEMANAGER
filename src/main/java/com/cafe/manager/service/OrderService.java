package com.cafe.manager.service;
import com.cafe.manager.dto.OrderSplitRequest;

import com.cafe.manager.dto.OrderCreateRequest;
import com.cafe.manager.dto.OrderPayRequest;
import com.cafe.manager.entity.Order;

import java.time.LocalDate;
import java.util.List;

public interface OrderService {
    Order createOrder(OrderCreateRequest request);
    Order payOrder(OrderPayRequest request);
    List<Order> findOpenOrders();
    List<Order> findOrders(LocalDate from, LocalDate to);
    Order findById(Long id);   
    Order cancelOrder(Long orderId, String reason);

Order mergeOrder(Long sourceOrderId, Long targetOrderId);

Order moveOrderToTable(Long orderId, Long targetTableId);

Order splitOrder(OrderSplitRequest request);

}
