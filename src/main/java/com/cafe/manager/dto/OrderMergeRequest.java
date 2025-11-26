package com.cafe.manager.dto;

import jakarta.validation.constraints.NotNull;

public class OrderMergeRequest {

    @NotNull(message = "Thiếu hóa đơn nguồn")
    private Long sourceOrderId;

    @NotNull(message = "Thiếu hóa đơn đích")
    private Long targetOrderId;

    public Long getSourceOrderId() {
        return sourceOrderId;
    }

    public void setSourceOrderId(Long sourceOrderId) {
        this.sourceOrderId = sourceOrderId;
    }

    public Long getTargetOrderId() {
        return targetOrderId;
    }

    public void setTargetOrderId(Long targetOrderId) {
        this.targetOrderId = targetOrderId;
    }
}
