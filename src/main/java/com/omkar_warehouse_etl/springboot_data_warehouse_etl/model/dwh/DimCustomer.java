package com.omkar_warehouse_etl.springboot_data_warehouse_etl.model.dwh;

public class DimCustomer {
    private Long customerId;
    private String customerName;

    // getters & setters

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

}