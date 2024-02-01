package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import com.lipalater.loan.domain.loan.account.model.PostDatedChecks;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostDatedChecksJpaRepository extends JpaRepository<PostDatedChecks, Long> {

  PostDatedChecks findByLoanRepaymentScheduleInstallmentAndStatus(
      LoanRepaymentScheduleInstallment loanRepaymentScheduleInstallment, Integer status);

}
