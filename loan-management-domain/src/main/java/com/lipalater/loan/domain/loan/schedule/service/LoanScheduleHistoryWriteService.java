package com.lipalater.loan.domain.loan.schedule.service;

import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import com.lipalater.loan.domain.loan.rescheduleloan.model.LoanRescheduleRequest;
import com.lipalater.loan.domain.loan.schedule.entity.LoanRepaymentScheduleHistory;
import java.util.List;


public interface LoanScheduleHistoryWriteService {

    List<LoanRepaymentScheduleHistory> createLoanScheduleArchive(List<LoanRepaymentScheduleInstallment> repaymentScheduleInstallments,
            Loan loan, LoanRescheduleRequest loanRescheduleRequest);

    void createAndSaveLoanScheduleArchive(List<LoanRepaymentScheduleInstallment> repaymentScheduleInstallments, Loan loan,
            LoanRescheduleRequest loanRescheduleRequest);

}
