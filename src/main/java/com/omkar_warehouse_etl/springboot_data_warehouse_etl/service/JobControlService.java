package com.omkar_warehouse_etl.springboot_data_warehouse_etl.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Service
public class JobControlService {

    private final JdbcTemplate postgresJdbcTemplate;

    public JobControlService(
            @Qualifier("postgresJdbcTemplate") JdbcTemplate postgresJdbcTemplate
    ) {
        this.postgresJdbcTemplate = postgresJdbcTemplate;
    }

    public LocalDateTime getLastRunTime() {
    return postgresJdbcTemplate.query(
            "SELECT last_run_time FROM etl_job_control WHERE job_name = 'order_etl'",
            rs -> rs.next() ? rs.getTimestamp(1).toLocalDateTime() : null
    );
}


    public void updateLastRunTime(LocalDateTime time) {
        postgresJdbcTemplate.update(
                "UPDATE etl_job_control SET last_run_time = ? WHERE job_name = 'order_etl'",
                time
        );
    }
}
