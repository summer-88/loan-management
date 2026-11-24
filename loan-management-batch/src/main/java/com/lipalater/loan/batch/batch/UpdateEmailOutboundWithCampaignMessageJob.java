package com.lipalater.loan.batch.batch;

import com.lipalater.loan.batch.enums.JobName;
import com.lipalater.loan.batch.listener.DemoChunkListener;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;

@Component
@RequiredArgsConstructor
@Slf4j
public class UpdateEmailOutboundWithCampaignMessageJob {

  @Bean(name = "updateEmailOutboundWithCampaignMessage")
  public Job job(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
    return new JobBuilder(JobName.UPDATE_EMAIL_OUTBOUND_WITH_CAMPAIGN_MESSAGE.name(),
        jobRepository).start(step(jobRepository, transactionManager))
        .listener(new DemoChunkListener()).build();
  }

  private Step step(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
    return new StepBuilder(JobName.UPDATE_EMAIL_OUTBOUND_WITH_CAMPAIGN_MESSAGE.name(),
        jobRepository)
        .tasklet((contribution, chunkContext) -> {
          log.info("===> execute step");
          return RepeatStatus.FINISHED;
        }, transactionManager)
        .exceptionHandler((context, throwable) -> log.error("===> error: ", throwable))
        .allowStartIfComplete(true)
        .build();
  }
}
