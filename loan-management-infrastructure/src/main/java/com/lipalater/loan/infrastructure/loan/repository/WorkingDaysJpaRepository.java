package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.infrastructure.loan.entity.WorkingDaysEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkingDaysJpaRepository extends JpaRepository<WorkingDaysEntity, Long> {

}