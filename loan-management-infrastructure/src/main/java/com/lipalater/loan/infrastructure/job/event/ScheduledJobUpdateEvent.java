package com.lipalater.loan.infrastructure.job.event;

import com.lipalater.loan.infrastructure.job.entity.ScheduledJobDetail;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class ScheduledJobUpdateEvent extends ApplicationEvent {

    private final ScheduledJobDetail jobDetail;

    public ScheduledJobUpdateEvent(Object source, ScheduledJobDetail jobDetail) {
        super(source);
        this.jobDetail = jobDetail;
    }
}
