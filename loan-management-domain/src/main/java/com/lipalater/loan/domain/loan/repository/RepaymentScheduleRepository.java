package com.lipalater.loan.domain.loan.repository;

import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import com.lipalater.loan.domain.shared.BaseRepository;

public interface RepaymentScheduleRepository extends
    BaseRepository<LoanRepaymentScheduleInstallment, Long> {

}
