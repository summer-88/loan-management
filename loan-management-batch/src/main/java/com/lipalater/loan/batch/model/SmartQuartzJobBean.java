package com.lipalater.loan.batch.model;

import com.google.gson.Gson;
import com.lipalater.loan.batch.scheduler.SimpleTaskManager;
import com.lipalater.loan.infrastructure.job.entity.ScheduledJobDetail;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.quartz.QuartzJobBean;


@SuppressWarnings("all")
public class SmartQuartzJobBean extends QuartzJobBean {

    private SimpleTaskManager taskManager;

    @Autowired
    public void setTaskManager(SimpleTaskManager taskManager) {
        this.taskManager = taskManager;
    }

    private final Gson gson = new Gson();

    @Override
    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {
        JobDataMap data = context.getMergedJobDataMap();
        String json = data.get("bean").toString();
        ScheduledJobDetail bean = gson.fromJson(json, ScheduledJobDetail.class);
        if (bean != null) {
            taskManager.execute(bean, data);
        }
    }
}
