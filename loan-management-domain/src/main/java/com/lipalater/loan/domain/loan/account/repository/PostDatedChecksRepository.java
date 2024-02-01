package com.lipalater.loan.domain.loan.account.repository;

import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import com.lipalater.loan.domain.loan.account.model.PostDatedChecks;
import com.lipalater.loan.domain.shared.BaseRepository;

public interface PostDatedChecksRepository extends BaseRepository<PostDatedChecks, Long> {

  PostDatedChecks findByLoanRepaymentScheduleInstallmentAndStatus(
      LoanRepaymentScheduleInstallment loanRepaymentScheduleInstallment, Integer status);

}
