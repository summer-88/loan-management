package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.infrastructure.loan.entity.LoanChargeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanChargeJpaRepository extends JpaRepository<LoanChargeEntity, Long> {

}
