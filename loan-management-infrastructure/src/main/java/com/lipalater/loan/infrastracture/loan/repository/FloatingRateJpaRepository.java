package com.lipalater.loan.infrastracture.loan.repository;

import com.lipalater.loan.infrastracture.loan.entity.FloatingRateEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FloatingRateJpaRepository extends JpaRepository<FloatingRateEntity, Long> {

}