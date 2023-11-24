package com.lipalater.loan.infrastracture.loan.repository;

import com.lipalater.loan.infrastracture.loan.entity.LoanChargeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanChargeJpaRepository extends JpaRepository<LoanChargeEntity, Integer> {

}
