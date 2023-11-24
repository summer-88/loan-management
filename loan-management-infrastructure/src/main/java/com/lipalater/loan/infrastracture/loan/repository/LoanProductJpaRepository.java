package com.lipalater.loan.infrastracture.loan.repository;

import com.lipalater.loan.infrastracture.loan.entity.LoanProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface LoanProductJpaRepository extends JpaRepository<LoanProductEntity, Integer>,
    JpaSpecificationExecutor<LoanProductEntity> {

}
