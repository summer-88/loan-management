package com.lipalater.loan.infrastructure.job.event;

import com.lipalater.loan.infrastructure.job.entity.ScheduledJobDetail;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class ScheduledJobSaveEvent extends ApplicationEvent {

    private final ScheduledJobDetail jobDetail;

    public ScheduledJobSaveEvent(Object source, ScheduledJobDetail jobDetail) {
        super(source);
        this.jobDetail = jobDetail;
    }

}
