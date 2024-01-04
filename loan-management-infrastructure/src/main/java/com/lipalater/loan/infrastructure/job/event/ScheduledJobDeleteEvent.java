package com.lipalater.loan.infrastructure.job.event;

import com.lipalater.loan.infrastructure.job.entity.ScheduledJobDetail;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class ScheduledJobDeleteEvent extends ApplicationEvent {

    private final ScheduledJobDetail jobDetail;

    public ScheduledJobDeleteEvent(Object source, ScheduledJobDetail jobDetail) {
        super(source);
        this.jobDetail = jobDetail;
    }
}
