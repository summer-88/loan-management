package com.lipalater.loan.infrastructure.job.service;

import com.lipalater.loan.infrastructure.job.entity.ScheduledJobDetail;

public interface ScheduledJobDetailService {

    boolean exist(String name, String group);

    ScheduledJobDetail getById(long id);

    ScheduledJobDetail save(ScheduledJobDetail scheduledJobDetail);

    ScheduledJobDetail update(ScheduledJobDetail scheduledJobDetail);

    void delete(Long id);

    void updateState(Long id);
}
