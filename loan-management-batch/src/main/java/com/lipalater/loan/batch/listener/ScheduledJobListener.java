package com.lipalater.loan.batch.listener;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.lipalater.loan.batch.exception.TaskException;
import com.lipalater.loan.batch.model.CommonTaskExecutor;
import com.lipalater.loan.batch.model.ConcurrentTaskExecutor;
import com.lipalater.loan.infrastructure.job.entity.ScheduledJobDetail;
import com.lipalater.loan.infrastructure.job.event.ScheduledJobDeleteEvent;
import com.lipalater.loan.infrastructure.job.event.ScheduledJobSaveEvent;
import com.lipalater.loan.infrastructure.job.event.ScheduledJobUpdateEvent;
import com.lipalater.loan.infrastructure.job.event.ScheduledJobUpdateStateEvent;
import lombok.RequiredArgsConstructor;
import org.quartz.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class ScheduledJobListener implements InitializingBean {

    private final Logger logger = LoggerFactory.getLogger(ScheduledJobListener.class);

    private final Scheduler scheduler;
    private final SimpleJobListener simpleJobListener;
    private final SimpleTriggerListener simpleTriggerListener;
    private final SimpleSchedulerListener simpleSchedulerListener;

    private final Gson gson = new GsonBuilder().create();

    @Override
    public void afterPropertiesSet() throws Exception {
        scheduler.getListenerManager().addSchedulerListener(simpleSchedulerListener);
        scheduler.getListenerManager().addJobListener(simpleJobListener);
        scheduler.getListenerManager().addTriggerListener(simpleTriggerListener);
    }

    private JobDetail createJoBDetail(ScheduledJobDetail jobDetail) {

        if (!StringUtils.hasText(jobDetail.getCron())) {
            jobDetail.setCron("0 */1 * * * ?");
        }

        if (StringUtils.hasText(jobDetail.getJsonParam())) {
            gson.fromJson(jobDetail.getJsonParam(), Map.class);
        }

        Class<? extends Job> jobClass = "1".equals(jobDetail.getConcurrent()) ? ConcurrentTaskExecutor.class : CommonTaskExecutor.class;
        JobDetail detail = JobBuilder.newJob(jobClass)
                .withIdentity(JobKey.jobKey(jobDetail.getName(), jobDetail.getGroup()))
                .withDescription(jobDetail.getDesc())
                .storeDurably()
                .build();

        detail.getJobDataMap().put("bean", gson.toJson(jobDetail));

        return detail;
    }


    @EventListener
    public void onScheduledJobSave(ScheduledJobSaveEvent event) {
        ScheduledJobDetail jobDetail = event.getJobDetail();
        logger.info("===> onScheduledJobSave: {}", gson.toJson(jobDetail));
        if (jobDetail != null) {
            JobDetail detail = createJoBDetail(jobDetail);

            try {
                scheduler.addJob(detail, false);
            } catch (Exception e) {
                throw new TaskException(e);
            }
        }
    }

    @EventListener
    public void onScheduledJobUpdate(ScheduledJobUpdateEvent event) {
        ScheduledJobDetail jobDetail = event.getJobDetail();
        logger.info("===> onScheduledJobUpdate: {}", gson.toJson(jobDetail));
        if (jobDetail != null) {
            try {
                TriggerKey triggerKey = TriggerKey.triggerKey(jobDetail.getName(), jobDetail.getGroup());
                JobKey jobKey = JobKey.jobKey(jobDetail.getName(), jobDetail.getGroup());

                Trigger trigger = scheduler.getTrigger(triggerKey);
                if (trigger != null) {
                    Trigger.TriggerState triggerState = scheduler.getTriggerState(triggerKey);
                    if (triggerState == Trigger.TriggerState.NORMAL) {
                        scheduler.pauseJob(jobKey);
                    }
                    scheduler.unscheduleJob(triggerKey);
                }

                JobDetail detail = createJoBDetail(jobDetail);

                scheduler.addJob(detail, true);
            } catch (Exception e) {
                throw new TaskException(e);
            }
        }
    }

    @EventListener
    public void onScheduledJobDelete(ScheduledJobDeleteEvent event) {
        ScheduledJobDetail jobDetail = event.getJobDetail();
        logger.info("===> onScheduledJobDelete: {}", gson.toJson(jobDetail));
        if (jobDetail != null) {
            try {
                JobKey jobKey = JobKey.jobKey(jobDetail.getName(), jobDetail.getGroup());
                JobDetail detail = scheduler.getJobDetail(jobKey);
                if (detail != null) {
                    scheduler.pauseJob(JobKey.jobKey(jobDetail.getName(), jobDetail.getGroup()));
                    scheduler.unscheduleJob(TriggerKey.triggerKey(jobDetail.getName(), jobDetail.getGroup()));
                    scheduler.deleteJob(jobKey);
                }
            } catch (Exception e) {
                throw new TaskException(e);
            }
        }
    }

    @EventListener
    public void onScheduledJobUpdateState(ScheduledJobUpdateStateEvent event) {
        ScheduledJobDetail jobDetail = event.getJobDetail();
        logger.info("===> onScheduledJobUpdateState: {}", gson.toJson(jobDetail));
        if (jobDetail != null) {
            try {
                TriggerKey triggerKey = TriggerKey.triggerKey(jobDetail.getName(), jobDetail.getGroup());
                JobKey jobKey = JobKey.jobKey(jobDetail.getName(), jobDetail.getGroup());

                Trigger trigger = scheduler.getTrigger(triggerKey);
                if (trigger == null) {
                    trigger = TriggerBuilder.newTrigger().withDescription(jobDetail.getDesc()).withIdentity(triggerKey).withSchedule(CronScheduleBuilder.cronSchedule(jobDetail.getCron())).forJob(jobKey).build();
                    scheduler.scheduleJob(trigger);
                } else {
                    Trigger.TriggerState triggerState = scheduler.getTriggerState(triggerKey);
                    if (triggerState == Trigger.TriggerState.NONE) {
                        scheduler.scheduleJob(trigger);
                    } else if (triggerState == Trigger.TriggerState.PAUSED) {
                        scheduler.resumeJob(jobKey);
                    } else if (triggerState == Trigger.TriggerState.NORMAL) {
                        scheduler.pauseJob(jobKey);
                    } else {
                        scheduler.resumeJob(jobKey);
                    }
                }
            } catch (Exception e) {
                throw new TaskException(e);
            }
        }
    }
}
