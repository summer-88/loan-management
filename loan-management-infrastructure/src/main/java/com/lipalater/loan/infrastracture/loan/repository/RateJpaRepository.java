package com.lipalater.loan.infrastracture.loan.repository;

import com.lipalater.loan.infrastracture.loan.entity.RateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface RateJpaRepository extends JpaRepository<RateEntity, Long>,
    JpaSpecificationExecutor<RateEntity> {

}
