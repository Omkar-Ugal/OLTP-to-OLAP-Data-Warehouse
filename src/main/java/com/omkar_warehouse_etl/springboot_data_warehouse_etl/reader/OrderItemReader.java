package com.omkar_warehouse_etl.springboot_data_warehouse_etl.reader;

import com.omkar_warehouse_etl.springboot_data_warehouse_etl.model.oltp.OrderEntity;
import com.omkar_warehouse_etl.springboot_data_warehouse_etl.service.JobControlService;

import org.springframework.batch.item.ItemReader;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.util.Iterator;
import java.util.List;

@Component
public class OrderItemReader implements ItemReader<OrderEntity> {

    private final JdbcTemplate jdbcTemplate;
    private Iterator<OrderEntity> iterator;

   public OrderItemReader(
            @Qualifier("mysqlJdbcTemplate") JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public OrderEntity read() {
        if (iterator == null) {
            List<OrderEntity> orders = jdbcTemplate.query(
                "SELECT order_id, customer_id, customer_name, total_amount, order_date, updated_at FROM orders",
                (rs, rowNum) -> {
                    OrderEntity o = new OrderEntity();
                    o.setOrderId(rs.getLong("order_id"));
                    o.setCustomerId(rs.getLong("customer_id"));
                    o.setCustomerName(rs.getString("customer_name"));
                    o.setTotalAmount(rs.getDouble("total_amount"));
                    o.setOrderDate(rs.getDate("order_date").toLocalDate());
                    o.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
                    return o;
                }
            );
            iterator = orders.iterator();
        }
        return iterator.hasNext() ? iterator.next() : null;
    }
}
