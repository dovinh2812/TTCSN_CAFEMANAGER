package com.cafe.manager.dto;

import jakarta.validation.constraints.NotNull;

public class OrderCancelRequest {

    @NotNull(message = "Thiếu mã hóa đơn")
    private Long orderId;

    private String reason; // có thể NULL

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
