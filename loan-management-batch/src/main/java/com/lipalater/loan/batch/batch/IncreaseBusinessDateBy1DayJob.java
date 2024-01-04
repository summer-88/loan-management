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
public class IncreaseBusinessDateBy1DayJob {

    private final Logger logger = LoggerFactory.getLogger(IncreaseBusinessDateBy1DayJob.class);

    @Bean(name = "increaseBusinessDateBy1Day")
    public Job job(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new JobBuilder(JobName.INCREASE_BUSINESS_DATE_BY_1_DAY.name(), jobRepository).start(
                        step(jobRepository, transactionManager))
                .listener(new DemoChunkListener()).build();
    }

    private Step step(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder(JobName.INCREASE_BUSINESS_DATE_BY_1_DAY.name(), jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    logger.info("===> execute step");
                    return RepeatStatus.FINISHED;
                }, transactionManager)
                .exceptionHandler((context, throwable) -> logger.error("===> error: ", throwable))
                .allowStartIfComplete(true)
                .build();
    }
}
