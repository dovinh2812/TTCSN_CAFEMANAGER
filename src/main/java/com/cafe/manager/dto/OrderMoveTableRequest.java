package com.cafe.manager.dto;

import jakarta.validation.constraints.NotNull;

public class OrderMoveTableRequest {

    @NotNull(message = "Thiếu mã hóa đơn")
    private Long orderId;

    @NotNull(message = "Thiếu mã bàn mới")
    private Long targetTableId;

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getTargetTableId() {
        return targetTableId;
    }

    public void setTargetTableId(Long targetTableId) {
        this.targetTableId = targetTableId;
    }
}
