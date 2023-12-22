package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.infrastructure.loan.entity.LoanEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface LoanJpaRepository extends JpaRepository<LoanEntity, Long>,
    JpaSpecificationExecutor<LoanEntity> {

}
