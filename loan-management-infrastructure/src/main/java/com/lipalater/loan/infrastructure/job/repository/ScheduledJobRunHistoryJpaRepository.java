package com.lipalater.loan.infrastructure.job.repository;

import com.lipalater.loan.infrastructure.job.entity.ScheduledJobRunHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ScheduledJobRunHistoryJpaRepository extends
    JpaRepository<ScheduledJobRunHistory, Long>, JpaSpecificationExecutor<ScheduledJobRunHistory> {

}
