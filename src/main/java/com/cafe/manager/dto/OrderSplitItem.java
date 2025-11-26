package com.cafe.manager.dto;

import jakarta.validation.constraints.NotNull;

public class OrderSplitItem {

    @NotNull(message = "Thiếu mã dòng hóa đơn")
    private Long orderItemId;

    @NotNull(message = "Thiếu số lượng tách")
    private Integer quantity;

    public Long getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(Long orderItemId) {
        this.orderItemId = orderItemId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
