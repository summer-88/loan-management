package com.lipalater.loan.batch.task;

import jakarta.annotation.Resource;
import java.util.Date;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.job.parameters.InvalidJobParametersException;
import org.springframework.batch.core.launch.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.launch.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.batch.core.launch.JobRestartException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AccountRunningBalanceUpdateTask {

  private final JobOperator jobOperator;

  @Resource(name = "accountRunningBalanceUpdate")
  private Job targetJob;

  public void run(Map<?, ?> map)
      throws JobInstanceAlreadyCompleteException, JobExecutionAlreadyRunningException, InvalidJobParametersException, JobRestartException {
    jobOperator.start(targetJob,
        new JobParametersBuilder().addDate("timestamp", new Date()).toJobParameters());
  }
}
