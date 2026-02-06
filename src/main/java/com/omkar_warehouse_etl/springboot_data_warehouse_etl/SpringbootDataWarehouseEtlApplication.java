package com.omkar_warehouse_etl.springboot_data_warehouse_etl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;

@SpringBootApplication
@EnableBatchProcessing
public class SpringbootDataWarehouseEtlApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootDataWarehouseEtlApplication.class, args);
	}

}
