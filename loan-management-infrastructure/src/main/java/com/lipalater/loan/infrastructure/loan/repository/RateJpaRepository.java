package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.infrastructure.loan.entity.RateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface RateJpaRepository extends JpaRepository<RateEntity, Long>,
    JpaSpecificationExecutor<RateEntity> {

}
