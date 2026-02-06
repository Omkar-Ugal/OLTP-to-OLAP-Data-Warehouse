package com.omkar_warehouse_etl.springboot_data_warehouse_etl.controller;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/jobs")
public class JobTriggerController {

    private final JobLauncher jobLauncher;
    private final Job orderEtlJob;

    public JobTriggerController(
            JobLauncher jobLauncher,
            @Qualifier("orderEtlJob") Job orderEtlJob
    ) {
        this.jobLauncher = jobLauncher;
        this.orderEtlJob = orderEtlJob;
    }

    @PostMapping("/order-etl")
    public String runJob() throws Exception {

        JobParameters params = new JobParametersBuilder()
                .addLong("run.id", System.currentTimeMillis())
                .toJobParameters();

        jobLauncher.run(orderEtlJob, params);

        return "Order ETL Job Started";
    }
}
