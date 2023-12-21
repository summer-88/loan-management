package com.lipalater.loan.batch.task;

import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
@RequiredArgsConstructor
public class DemoTask implements ApplicationContextAware, InitializingBean {

    private final static String JOB_NAME = "job";
    private static Job targetJob;
    private final JobLauncher jobLauncher;
    private ApplicationContext applicationContext;


    @Override
    public void setApplicationContext(@Nonnull ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    @Override
    public void afterPropertiesSet() {
        targetJob = ( Job ) this.applicationContext.getBean(JOB_NAME);
    }


    @SneakyThrows
    @Scheduled(fixedRate = 60 * 1000)
    public void doTask() {
        jobLauncher.run(targetJob, new JobParametersBuilder().addDate("date", new Date()).toJobParameters());
    }
}
