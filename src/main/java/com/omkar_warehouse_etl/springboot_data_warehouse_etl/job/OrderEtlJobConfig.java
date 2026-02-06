package com.omkar_warehouse_etl.springboot_data_warehouse_etl.job;

import com.omkar_warehouse_etl.springboot_data_warehouse_etl.model.oltp.OrderEntity;
import com.omkar_warehouse_etl.springboot_data_warehouse_etl.model.dwh.OrderDwhRecord;
import com.omkar_warehouse_etl.springboot_data_warehouse_etl.reader.OrderItemReader;
import com.omkar_warehouse_etl.springboot_data_warehouse_etl.processor.OrderItemProcessor;
import com.omkar_warehouse_etl.springboot_data_warehouse_etl.writer.OrderItemWriter;

import javax.sql.DataSource;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableBatchProcessing
public class OrderEtlJobConfig {

    private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;

    public OrderEtlJobConfig(
            JobRepository jobRepository,
            PlatformTransactionManager transactionManager
    ) {
        this.jobRepository = jobRepository;
        this.transactionManager = transactionManager;
    }

    @Bean
    public Job orderEtlJob(Step orderEtlStep) {
        return new JobBuilder("orderEtlJob", jobRepository)
                .start(orderEtlStep)
                .build();
    }

    @Bean
    public Step orderEtlStep(
            ItemReader<OrderEntity> reader,
            ItemProcessor<OrderEntity, OrderDwhRecord> processor,
            ItemWriter<OrderDwhRecord> writer
    ) {
        return new StepBuilder("orderEtlStep", jobRepository)
                .<OrderEntity, OrderDwhRecord>chunk(10, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }
}
