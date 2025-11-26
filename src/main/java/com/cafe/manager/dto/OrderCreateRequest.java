package com.cafe.manager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class OrderCreateRequest {

    @NotNull(message = "Thiếu mã nhân viên")
    private Long employeeId;

    @NotBlank(message = "Thiếu loại hóa đơn")
    private String orderType;   // AT_COUNTER / TAKE_AWAY / AT_TABLE

    private String note;

    // 🟢 BÀN ÁP DỤNG CHO HÓA ĐƠN (có thể null nếu order mang đi/quầy)
    private Long tableId;

    @NotNull(message = "Thiếu danh sách món")
    private List<OrderItemRequest> items;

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

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Long getTableId() {          // 👈 HÀM NÀY ĐANG BỊ THIẾU
        return tableId;
    }

    public void setTableId(Long tableId) {
        this.tableId = tableId;
    }

    public List<OrderItemRequest> getItems() {
        return items;
    }

    public void setItems(List<OrderItemRequest> items) {
        this.items = items;
    }
}
