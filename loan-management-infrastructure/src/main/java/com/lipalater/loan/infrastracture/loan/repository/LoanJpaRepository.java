package com.lipalater.loan.infrastracture.loan.repository;

import com.lipalater.loan.infrastracture.loan.entity.LoanEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface LoanJpaRepository extends JpaRepository<LoanEntity, Integer>,
    JpaSpecificationExecutor<LoanEntity> {

}
