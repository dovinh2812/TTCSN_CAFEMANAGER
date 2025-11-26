package com.cafe.manager.service.impl;

import com.cafe.manager.dto.OrderCreateRequest;
import com.cafe.manager.dto.OrderItemRequest;
import com.cafe.manager.dto.OrderPayRequest;
import com.cafe.manager.dto.OrderSplitItem;
import com.cafe.manager.dto.OrderSplitRequest;
import com.cafe.manager.entity.CafeTable;
import com.cafe.manager.entity.Employee;
import com.cafe.manager.entity.Order;
import com.cafe.manager.entity.OrderItem;
import com.cafe.manager.entity.Product;
import com.cafe.manager.repository.CafeTableRepository;
import com.cafe.manager.repository.EmployeeRepository;
import com.cafe.manager.repository.OrderItemRepository;
import com.cafe.manager.repository.OrderRepository;
import com.cafe.manager.repository.ProductRepository;
import com.cafe.manager.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final CafeTableRepository cafeTableRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final EmployeeRepository employeeRepository;
    private final ProductRepository productRepository;

    public OrderServiceImpl(OrderRepository orderRepository,
                            OrderItemRepository orderItemRepository,
                            EmployeeRepository employeeRepository,
                            ProductRepository productRepository,
                            CafeTableRepository cafeTableRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.employeeRepository = employeeRepository;
        this.productRepository = productRepository;
        this.cafeTableRepository = cafeTableRepository;
    }

    @Override
    public Order createOrder(OrderCreateRequest request) {
        Employee emp = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhân viên"));

        Order order = new Order();
        order.setOrderType(request.getOrderType());
        order.setEmployee(emp);
        order.setNote(request.getNote());
        order.setOrderCode(generateOrderCode());
        order.setStatus("OPEN");

        // nếu request có tableId (AT_TABLE) thì gán bàn luôn (nếu DTO có)
        if (request.getTableId() != null) {
            CafeTable table = cafeTableRepository.findById(request.getTableId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy bàn"));
            order.setTable(table);
            table.setStatus("SERVING");
        }

        order = orderRepository.save(order);

        BigDecimal subtotal = BigDecimal.ZERO;

        for (OrderItemRequest itemReq : request.getItems()) {
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(itemReq.getQuantity());
            item.setUnitPrice(product.getPrice());

            BigDecimal lineTotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(itemReq.getQuantity()));
            item.setLineTotal(lineTotal);
            item.setNote(itemReq.getNote());

            orderItemRepository.save(item);

            subtotal = subtotal.add(lineTotal);
            order.getItems().add(item);
        }

        order.setSubtotal(subtotal);
        order.setDiscountAmount(BigDecimal.ZERO);
        order.setTotalAmount(subtotal);
        return orderRepository.save(order);
    }

    @Override
    public Order payOrder(OrderPayRequest request) {
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hóa đơn"));

        if (!"OPEN".equals(order.getStatus())) {
            throw new RuntimeException("Chỉ thanh toán được hóa đơn đang mở");
        }

        BigDecimal discount = request.getDiscountAmount() != null
                ? request.getDiscountAmount()
                : BigDecimal.ZERO;
        order.setDiscountAmount(discount);

        BigDecimal total = order.getSubtotal().subtract(discount);
        if (total.compareTo(BigDecimal.ZERO) < 0) {
            total = BigDecimal.ZERO;
        }
        order.setTotalAmount(total);
        order.setPaymentMethod(request.getPaymentMethod());
        order.setStatus("PAID");
        order.setPaidAt(LocalDateTime.now());

        // nếu có bàn thì sau khi thanh toán có thể chuyển trạng thái bàn (tuỳ logic)
        if (order.getTable() != null) {
            order.getTable().setStatus("EMPTY");
        }

        return orderRepository.save(order);
    }

    @Override
    public List<Order> findOpenOrders() {
        return orderRepository.findByStatus("OPEN");
    }

    @Override
    public List<Order> findOrders(LocalDate from, LocalDate to) {
        LocalDateTime start = from.atStartOfDay();
        LocalDateTime end = to.plusDays(1).atStartOfDay().minusSeconds(1);
        return orderRepository.findByCreatedAtBetween(start, end);
    }

    @Override
    public Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hóa đơn"));
    }

    private String generateOrderCode() {
        Order last = orderRepository.findTopByOrderByIdDesc();
        long next = last == null ? 1 : last.getId() + 1;
        return String.format("HD%05d", next);
    }

    @Override
    public Order cancelOrder(Long orderId, String reason) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hóa đơn"));
        if ("PAID".equals(order.getStatus())) {
            throw new RuntimeException("Không thể hủy hóa đơn đã thanh toán");
        }
        order.setStatus("CANCELED");
        order.setCancelReason(reason);

        if (order.getTable() != null) {
            order.getTable().setStatus("EMPTY");
        }
        return orderRepository.save(order);
    }

    @Override
    public Order mergeOrder(Long sourceOrderId, Long targetOrderId) {
        if (sourceOrderId.equals(targetOrderId)) {
            throw new RuntimeException("Không thể gộp cùng một hóa đơn");
        }
        Order source = orderRepository.findById(sourceOrderId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hóa đơn nguồn"));
        Order target = orderRepository.findById(targetOrderId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hóa đơn đích"));

        if (!"OPEN".equals(source.getStatus()) || !"OPEN".equals(target.getStatus())) {
            throw new RuntimeException("Chỉ gộp hóa đơn đang mở");
        }

        for (OrderItem oi : source.getItems()) {
            OrderItem newItem = new OrderItem();
            newItem.setOrder(target);
            newItem.setProduct(oi.getProduct());
            newItem.setQuantity(oi.getQuantity());
            newItem.setUnitPrice(oi.getUnitPrice());
            newItem.setLineTotal(oi.getLineTotal());
            newItem.setNote(oi.getNote());
            orderItemRepository.save(newItem);

            target.getItems().add(newItem);
        }

        // tính lại tổng tiền sau khi gộp
        recalcSubtotal(target);
        orderRepository.save(target);

        // hủy hóa đơn nguồn
        source.setStatus("CANCELED");
        return orderRepository.save(source);
    }

    @Override
    public Order moveOrderToTable(Long orderId, Long targetTableId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hóa đơn"));

        if (!"OPEN".equals(order.getStatus())) {
            throw new RuntimeException("Chỉ chuyển được hóa đơn đang mở");
        }

        CafeTable table = cafeTableRepository.findById(targetTableId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bàn"));

        order.setTable(table);
        table.setStatus("SERVING");
        return orderRepository.save(order);
    }

    @Override
    public Order splitOrder(OrderSplitRequest request) {
        Order source = orderRepository.findById(request.getSourceOrderId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hóa đơn nguồn"));
        if (!"OPEN".equals(source.getStatus())) {
            throw new RuntimeException("Chỉ tách được hóa đơn đang mở");
        }

        Employee emp = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy nhân viên"));

        Order newOrder = new Order();
        newOrder.setOrderType(request.getOrderType());
        newOrder.setEmployee(emp);
        newOrder.setOrderCode(generateOrderCode());
        newOrder.setStatus("OPEN");

        if (request.getTableId() != null) {
            CafeTable t = cafeTableRepository.findById(request.getTableId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy bàn"));
            newOrder.setTable(t);
            t.setStatus("SERVING");
        }

        newOrder = orderRepository.save(newOrder);

        BigDecimal newSubtotal = BigDecimal.ZERO;
        var map = source.getItems().stream()
                .collect(java.util.stream.Collectors.toMap(OrderItem::getId, it -> it));

        for (OrderSplitItem si : request.getItems()) {
            OrderItem srcItem = map.get(si.getOrderItemId());
            if (srcItem == null) continue;

            if (si.getQuantity() <= 0 || si.getQuantity() > srcItem.getQuantity()) {
                throw new RuntimeException("Số lượng tách không hợp lệ");
            }

            // trừ số lượng bên hóa đơn gốc
            srcItem.setQuantity(srcItem.getQuantity() - si.getQuantity());
            BigDecimal movedTotal = srcItem.getUnitPrice()
                    .multiply(BigDecimal.valueOf(si.getQuantity()));
            srcItem.setLineTotal(srcItem.getLineTotal().subtract(movedTotal));
            orderItemRepository.save(srcItem);

            // thêm item vào hóa đơn mới
            OrderItem newItem = new OrderItem();
            newItem.setOrder(newOrder);
            newItem.setProduct(srcItem.getProduct());
            newItem.setQuantity(si.getQuantity());
            newItem.setUnitPrice(srcItem.getUnitPrice());
            newItem.setLineTotal(movedTotal);
            newItem.setNote(srcItem.getNote());
            orderItemRepository.save(newItem);

            newOrder.getItems().add(newItem);
            newSubtotal = newSubtotal.add(movedTotal);
        }

        // cập nhật lại subtotal & total cho 2 hóa đơn
        recalcSubtotal(source);

        newOrder.setSubtotal(newSubtotal);
        newOrder.setDiscountAmount(BigDecimal.ZERO);
        recalcSubtotal(newOrder);

        orderRepository.save(source);
        return orderRepository.save(newOrder);
    }

    private void recalcSubtotal(Order order) {
        BigDecimal sub = BigDecimal.ZERO;
        for (OrderItem oi : order.getItems()) {
            sub = sub.add(oi.getLineTotal());
        }
        order.setSubtotal(sub);
        if (order.getDiscountAmount() == null) {
            order.setDiscountAmount(BigDecimal.ZERO);
        }
        order.setTotalAmount(sub.subtract(order.getDiscountAmount()));
    }
}
