package com.lipalater.loan.batch.task;

import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.JobParametersInvalidException;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class AccountRunningBalanceUpdateTask {

    private final JobLauncher jobLauncher;

    @Resource(name = "accountRunningBalanceUpdate")
    private Job targetJob;

    public void run(Map<?, ?> map) throws JobInstanceAlreadyCompleteException, JobExecutionAlreadyRunningException, JobParametersInvalidException, JobRestartException {
        jobLauncher.run(targetJob, new JobParametersBuilder().addDate("timestamp", new Date()).toJobParameters());
    }
}
