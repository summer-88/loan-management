package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.loan.account.data.HolidayDetailDTO;
import com.lipalater.loan.domain.loan.account.data.LoanScheduleDTO;
import com.lipalater.loan.domain.loan.account.model.transactionprocessor.LoanRepaymentScheduleTransactionProcessor;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import java.math.MathContext;
import java.time.LocalDate;
import java.util.Set;


public interface LoanScheduleGenerator {

  LoanScheduleModel generate(MathContext mc, LoanApplicationTerms loanApplicationTerms,
      Set<LoanCharge> loanCharges,
      HolidayDetailDTO holidayDetailDTO);

  LoanScheduleDTO rescheduleNextInstallments(MathContext mc,
      LoanApplicationTerms loanApplicationTerms, Loan loan,
      HolidayDetailDTO holidayDetailDTO,
      LoanRepaymentScheduleTransactionProcessor loanRepaymentScheduleTransactionProcessor,
      LocalDate rescheduleFrom);

  LoanRepaymentScheduleInstallment calculatePrepaymentAmount(MonetaryCurrency currency,
      LocalDate onDate,
      LoanApplicationTerms loanApplicationTerms, MathContext mc, Loan loan,
      HolidayDetailDTO holidayDetailDTO,
      LoanRepaymentScheduleTransactionProcessor loanRepaymentScheduleTransactionProcessor);

}
