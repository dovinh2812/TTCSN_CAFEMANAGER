package com.cafe.manager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CafeTableDTO {

    private Long id;

    @NotBlank(message = "Vui lòng nhập tên bàn")
    private String tableName;

    private String area;       // Khu vực (ví dụ: Tầng 1, Ngoài trời...)
    private String status;     // EMPTY / SERVING / RESERVED...
    
    @NotNull(message = "Vui lòng nhập sức chứa")
    private Integer capacity;  // Số người tối đa

    private String note;       // Ghi chú (tùy chọn)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
