package com.omkar_warehouse_etl.springboot_data_warehouse_etl.model.oltp;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class OrderEntity {

    private Long orderId;
    private Long customerId;
    private String customerName;
    private Double totalAmount;
    private LocalDate orderDate;
    private LocalDateTime updatedAt;

    // ✅ DEFAULT constructor (Spring ke liye)
    public OrderEntity() {}

    // ✅ PARAMETERIZED constructor (Reader ke liye)
    public OrderEntity(
            Long orderId,
            Long customerId,
            String customerName,
            Double totalAmount,
            LocalDate orderDate,
            LocalDateTime updatedAt
    ) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.totalAmount = totalAmount;
        this.orderDate = orderDate;
        this.updatedAt = updatedAt;
    }

    // getters & setters
    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}