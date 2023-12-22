package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.infrastructure.loan.entity.LoanProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface LoanProductJpaRepository extends JpaRepository<LoanProductEntity, Long>,
    JpaSpecificationExecutor<LoanProductEntity> {

}
