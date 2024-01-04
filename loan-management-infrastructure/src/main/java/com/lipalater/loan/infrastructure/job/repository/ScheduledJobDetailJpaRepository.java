package com.lipalater.loan.infrastructure.job.repository;

import com.lipalater.loan.infrastructure.job.entity.ScheduledJobDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ScheduledJobDetailJpaRepository extends JpaRepository<ScheduledJobDetail, Long>,
    JpaSpecificationExecutor<ScheduledJobDetail> {

  boolean existsByNameAndGroup(String name, String group);
}
