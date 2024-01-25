package com.lipalater.loan.domain.loan.account.model.transactionprocessor;

import com.lipalater.loan.domain.loan.account.model.ChangedTransactionDetail;
import com.lipalater.loan.domain.loan.account.model.LoanCharge;
import com.lipalater.loan.domain.loan.account.model.LoanRepaymentScheduleInstallment;
import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.domain.loan.model.Money;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;


public interface LoanRepaymentScheduleTransactionProcessor {

  void handleTransaction(LoanTransaction loanTransaction, MonetaryCurrency currency,
      List<LoanRepaymentScheduleInstallment> installments,
      Set<LoanCharge> charges);

  ChangedTransactionDetail handleTransaction(LocalDate disbursementDate,
      List<LoanTransaction> repaymentsOrWaivers,
      MonetaryCurrency currency,
      List<LoanRepaymentScheduleInstallment> repaymentScheduleInstallments,
      Set<LoanCharge> charges);

  void handleWriteOff(LoanTransaction loanTransaction, MonetaryCurrency loanCurrency,
      List<LoanRepaymentScheduleInstallment> repaymentScheduleInstallments);

  Money handleRepaymentSchedule(List<LoanTransaction> transactionsPostDisbursement,
      MonetaryCurrency currency,
      List<LoanRepaymentScheduleInstallment> installments);

  /**
   * Used in interest recalculation to introduce new interest only installment.
   */
  boolean isInterestFirstRepaymentScheduleTransactionProcessor();

  void handleRefund(LoanTransaction loanTransaction, MonetaryCurrency currency,
      List<LoanRepaymentScheduleInstallment> installments,
      Set<LoanCharge> charges);

  void processTransactionsFromDerivedFields(List<LoanTransaction> transactionsPostDisbursement,
      MonetaryCurrency currency,
      List<LoanRepaymentScheduleInstallment> installments, Set<LoanCharge> charges);

}
