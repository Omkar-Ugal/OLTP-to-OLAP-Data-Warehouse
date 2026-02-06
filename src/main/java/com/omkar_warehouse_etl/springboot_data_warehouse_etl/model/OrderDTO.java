package com.omkar_warehouse_etl.springboot_data_warehouse_etl.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class OrderDTO {

    private Long orderId;
    private Long userId;
    private Integer userKey;
    private Integer dateKey;
    private BigDecimal orderAmount;
    private String orderStatus;
    private LocalDate orderDate;
}

