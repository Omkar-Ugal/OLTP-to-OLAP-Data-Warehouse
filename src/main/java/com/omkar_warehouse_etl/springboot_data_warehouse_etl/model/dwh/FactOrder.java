package com.omkar_warehouse_etl.springboot_data_warehouse_etl.model.dwh;

import java.math.BigDecimal;

public class FactOrder {
    private Long orderId;
    private BigDecimal totalAmount;

    // getters & setters
    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
}
