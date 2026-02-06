package com.omkar_warehouse_etl.springboot_data_warehouse_etl.model.dwh;

import java.time.LocalDate;

public class DimDate {
    private LocalDate orderDate;
    private int year;
    private int month;
    private int day;

    // getters & setters

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }
}