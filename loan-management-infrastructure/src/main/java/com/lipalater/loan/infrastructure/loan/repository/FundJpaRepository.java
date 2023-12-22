package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.infrastructure.loan.entity.FundEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface FundJpaRepository extends JpaRepository<FundEntity, Long>,
    JpaSpecificationExecutor<FundEntity> {

}
