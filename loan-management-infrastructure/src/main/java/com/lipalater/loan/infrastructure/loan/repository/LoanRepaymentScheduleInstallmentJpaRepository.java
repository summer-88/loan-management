package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepaymentScheduleInstallmentJpaRepository extends
    JpaRepository<LoanRepaymentScheduleInstallment, Long> {

}
