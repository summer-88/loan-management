package com.lipalater.loan.batch.config;

import org.springframework.boot.batch.autoconfigure.BatchTaskExecutor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration
public class SpringBatchConfig {

  /**
   * 作业执行线程池。加上 {@link BatchTaskExecutor} 后，Boot 的 Batch 自动配置会把它注入到
   * JobOperator，作业因此在线程池中异步执行；否则会退化为同步执行。
   */
  @Bean
  @BatchTaskExecutor
  public ThreadPoolTaskExecutor taskExecutor() {
    ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
    taskExecutor.setCorePoolSize(5);
    taskExecutor.setMaxPoolSize(10);
    taskExecutor.setQueueCapacity(200);
    taskExecutor.setThreadNamePrefix("batch-thread-");
    return taskExecutor;
  }
}
