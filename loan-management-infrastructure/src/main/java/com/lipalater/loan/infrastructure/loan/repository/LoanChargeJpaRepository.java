package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.domain.loan.account.model.LoanCharge;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanChargeJpaRepository extends JpaRepository<LoanCharge, Long> {

}
