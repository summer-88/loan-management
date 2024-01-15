package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.domain.loan.model.Rate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface RateJpaRepository extends JpaRepository<Rate, Long>,
    JpaSpecificationExecutor<Rate> {

}
