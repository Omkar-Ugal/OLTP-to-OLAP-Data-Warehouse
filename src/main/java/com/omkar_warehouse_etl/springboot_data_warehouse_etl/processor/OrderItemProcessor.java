package com.omkar_warehouse_etl.springboot_data_warehouse_etl.processor;

import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import com.omkar_warehouse_etl.springboot_data_warehouse_etl.model.oltp.OrderEntity;
import com.omkar_warehouse_etl.springboot_data_warehouse_etl.model.dwh.*;

import java.time.LocalDate;
import java.math.BigDecimal;

@Component
public class OrderItemProcessor
        implements ItemProcessor<OrderEntity, OrderDwhRecord> {

    @Override
    public OrderDwhRecord process(OrderEntity order) {

        OrderDwhRecord record = new OrderDwhRecord();
        record.setOrderId(order.getOrderId());
        record.setCustomerId(order.getCustomerId());
        record.setAmount(order.getTotalAmount());
        record.setOrderDate(order.getOrderDate());

        return record;
    }
}