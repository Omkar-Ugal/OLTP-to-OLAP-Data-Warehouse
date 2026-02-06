package com.omkar_warehouse_etl.springboot_data_warehouse_etl.writer;

import com.omkar_warehouse_etl.springboot_data_warehouse_etl.model.dwh.OrderDwhRecord;
import com.omkar_warehouse_etl.springboot_data_warehouse_etl.model.dwh.DimCustomer;
import com.omkar_warehouse_etl.springboot_data_warehouse_etl.model.dwh.DimDate;
import com.omkar_warehouse_etl.springboot_data_warehouse_etl.model.dwh.FactOrder;

import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderItemWriter implements ItemWriter<OrderDwhRecord> {

    private final JdbcTemplate postgresJdbcTemplate;

    public OrderItemWriter(
            @Qualifier("postgresJdbcTemplate") JdbcTemplate jdbcTemplate) {
        this.postgresJdbcTemplate = jdbcTemplate;
    }

    @Override
    public void write(Chunk<? extends OrderDwhRecord> items) {
        for (OrderDwhRecord r : items) {
            postgresJdbcTemplate.update(
                "INSERT INTO fact_orders(order_id, customer_id, amount, order_date) VALUES (?,?,?,?)",
                r.getOrderId(),
                r.getCustomerId(),
                r.getAmount(),
                r.getOrderDate()
            );
        }
    }
}
