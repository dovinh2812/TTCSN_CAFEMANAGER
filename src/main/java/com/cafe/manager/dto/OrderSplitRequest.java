package com.cafe.manager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class OrderSplitRequest {

    @NotNull(message = "Thiếu hóa đơn nguồn")
    private Long sourceOrderId;

    @NotNull(message = "Thiếu nhân viên thao tác")
    private Long employeeId;

    @NotBlank(message = "Thiếu loại hóa đơn mới")
    private String orderType; // AT_COUNTER / TAKE_AWAY / AT_TABLE

    private Long tableId; // nếu tách sang bàn khác

    @NotNull(message = "Thiếu danh sách món cần tách")
    private List<OrderSplitItem> items;

    public Long getSourceOrderId() {
        return sourceOrderId;
    }

    public void setSourceOrderId(Long sourceOrderId) {
        this.sourceOrderId = sourceOrderId;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public Long getTableId() {
        return tableId;
    }

    public void setTableId(Long tableId) {
        this.tableId = tableId;
    }

    public List<OrderSplitItem> getItems() {
        return items;
    }

    public void setItems(List<OrderSplitItem> items) {
        this.items = items;
    }
}
