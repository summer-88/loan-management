package com.lipalater.loan.infrastracture.loan.repository;

import com.lipalater.loan.infrastracture.loan.entity.FundEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface FundJpaRepository extends JpaRepository<FundEntity, Long>,
    JpaSpecificationExecutor<FundEntity> {

}
