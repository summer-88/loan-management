package com.lipalater.loan.batch.batch;

import com.lipalater.loan.batch.enums.JobName;
import com.lipalater.loan.batch.listener.DemoChunkListener;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;

@Component
@RequiredArgsConstructor
public class GenerateLoanlossProvisioningJob {

    private final Logger logger = LoggerFactory.getLogger(GenerateLoanlossProvisioningJob.class);

    @Bean(name = "generateLoanlossProvisioning")
    public Job job(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new JobBuilder(JobName.GENERATE_LOANLOSS_PROVISIONING.name(), jobRepository).start(
                        step(jobRepository, transactionManager))
                .listener(new DemoChunkListener()).build();
    }

    private Step step(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder(JobName.GENERATE_LOANLOSS_PROVISIONING.name(), jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    logger.info("===> execute step");
                    return RepeatStatus.FINISHED;
                }, transactionManager)
                .exceptionHandler((context, throwable) -> logger.error("===> error: ", throwable))
                .allowStartIfComplete(true)
                .build();
    }
}
