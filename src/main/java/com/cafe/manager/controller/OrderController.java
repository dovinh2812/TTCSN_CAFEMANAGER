package com.cafe.manager.controller;

import com.cafe.manager.dto.OrderCreateRequest;
import com.cafe.manager.dto.OrderPayRequest;
import com.cafe.manager.dto.OrderCancelRequest;
import com.cafe.manager.dto.OrderMergeRequest;
import com.cafe.manager.dto.OrderMoveTableRequest;
import com.cafe.manager.dto.OrderSplitRequest;
import com.cafe.manager.entity.Order;
import com.cafe.manager.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Order> create(@Valid @RequestBody OrderCreateRequest request) {
        return ResponseEntity.ok(orderService.createOrder(request));
    }

    @PostMapping("/pay")
    public ResponseEntity<Order> pay(@Valid @RequestBody OrderPayRequest request) {
        return ResponseEntity.ok(orderService.payOrder(request));
    }

    @GetMapping("/open")
    public ResponseEntity<List<Order>> findOpen() {
        return ResponseEntity.ok(orderService.findOpenOrders());
    }

    @GetMapping
    public ResponseEntity<List<Order>> findOrders(
            @RequestParam("from") String from,
            @RequestParam("to") String to
    ) {
        LocalDate f = LocalDate.parse(from);
        LocalDate t = LocalDate.parse(to);
        return ResponseEntity.ok(orderService.findOrders(f, t));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> findById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.findById(id));
    }

    @PostMapping("/cancel")
    public ResponseEntity<Order> cancel(@Valid @RequestBody OrderCancelRequest req) {
        return ResponseEntity.ok(orderService.cancelOrder(req.getOrderId(), req.getReason()));
    }

    @PostMapping("/merge")
    public ResponseEntity<Order> merge(@Valid @RequestBody OrderMergeRequest req) {
        return ResponseEntity.ok(orderService.mergeOrder(req.getSourceOrderId(), req.getTargetOrderId()));
    }

    @PostMapping("/move-table")
    public ResponseEntity<Order> moveTable(@Valid @RequestBody OrderMoveTableRequest req) {
        return ResponseEntity.ok(orderService.moveOrderToTable(req.getOrderId(), req.getTargetTableId()));
    }

    @PostMapping("/split")
    public ResponseEntity<Order> split(@Valid @RequestBody OrderSplitRequest req) {
        return ResponseEntity.ok(orderService.splitOrder(req));
    }
}
