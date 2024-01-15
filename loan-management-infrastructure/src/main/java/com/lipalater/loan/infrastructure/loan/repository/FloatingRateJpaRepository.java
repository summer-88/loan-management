package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.domain.loan.model.FloatingRate;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FloatingRateJpaRepository extends JpaRepository<FloatingRate, Long> {

  Optional<FloatingRate> findFirstByActiveIsTrueAndBaseLendingRateIsTrue();

}