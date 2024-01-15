package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.domain.organisation.workingdays.domain.WorkingDays;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkingDaysJpaRepository extends JpaRepository<WorkingDays, Long> {

}