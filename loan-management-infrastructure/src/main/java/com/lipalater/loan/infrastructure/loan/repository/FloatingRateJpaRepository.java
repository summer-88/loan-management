package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.infrastructure.loan.entity.FloatingRateEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FloatingRateJpaRepository extends JpaRepository<FloatingRateEntity, Long> {

}