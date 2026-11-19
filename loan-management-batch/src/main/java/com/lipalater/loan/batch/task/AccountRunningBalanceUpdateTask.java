package com.lipalater.loan.batch.task;

import jakarta.annotation.Resource;
import java.util.Date;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.job.parameters.InvalidJobParametersException;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.launch.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.launch.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.launch.JobRestartException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AccountRunningBalanceUpdateTask {

  private final JobLauncher jobLauncher;

  @Resource(name = "accountRunningBalanceUpdate")
  private Job targetJob;

  public void run(Map<?, ?> map)
      throws JobInstanceAlreadyCompleteException, JobExecutionAlreadyRunningException, InvalidJobParametersException, JobRestartException {
    jobLauncher.run(targetJob,
        new JobParametersBuilder().addDate("timestamp", new Date()).toJobParameters());
  }
}
