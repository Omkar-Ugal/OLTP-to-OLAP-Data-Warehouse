package com.omkar_warehouse_etl.springboot_data_warehouse_etl.model.dwh;


import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDwhRecord {

    private Long orderId;
    private Long customerId;
    private Double amount;
    private LocalDate orderDate;
}
