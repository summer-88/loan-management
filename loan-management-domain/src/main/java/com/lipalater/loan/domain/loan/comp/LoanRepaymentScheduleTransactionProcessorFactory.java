package com.lipalater.loan.domain.loan.comp;

import com.lipalater.loan.domain.loan.account.model.transactionprocessor.LoanRepaymentScheduleTransactionProcessor;
import com.lipalater.loan.domain.loan.account.model.transactionprocessor.impl.CreocoreLoanRepaymentScheduleTransactionProcessor;
import com.lipalater.loan.domain.loan.account.model.transactionprocessor.impl.EarlyPaymentLoanRepaymentScheduleTransactionProcessor;
import com.lipalater.loan.domain.loan.account.model.transactionprocessor.impl.FineractStyleLoanRepaymentScheduleTransactionProcessor;
import com.lipalater.loan.domain.loan.account.model.transactionprocessor.impl.HeavensFamilyLoanRepaymentScheduleTransactionProcessor;
import com.lipalater.loan.domain.loan.account.model.transactionprocessor.impl.InterestPrincipalPenaltyFeesOrderLoanRepaymentScheduleTransactionProcessor;
import com.lipalater.loan.domain.loan.account.model.transactionprocessor.impl.PrincipalInterestPenaltyFeesOrderLoanRepaymentScheduleTransactionProcessor;
import com.lipalater.loan.domain.loan.account.model.transactionprocessor.impl.RBILoanRepaymentScheduleTransactionProcessor;
import com.lipalater.loan.dto.product.loan.enums.TransactionProcessingStrategy;
import org.springframework.stereotype.Component;

@Component
public class LoanRepaymentScheduleTransactionProcessorFactory {

  public LoanRepaymentScheduleTransactionProcessor determineProcessor(
      final TransactionProcessingStrategy transactionProcessingStrategy) {

    LoanRepaymentScheduleTransactionProcessor processor = new PrincipalInterestPenaltyFeesOrderLoanRepaymentScheduleTransactionProcessor();

    if (transactionProcessingStrategy != null) {

      if (transactionProcessingStrategy.isStandardStrategy()) {
        processor = new FineractStyleLoanRepaymentScheduleTransactionProcessor();
      }

      if (transactionProcessingStrategy.isHeavensFamilyStrategy()) {
        processor = new HeavensFamilyLoanRepaymentScheduleTransactionProcessor();
      }

      if (transactionProcessingStrategy.isEarlyPaymentStrategy()) {
        processor = new EarlyPaymentLoanRepaymentScheduleTransactionProcessor();
      }

      if (transactionProcessingStrategy.isCreocoreStrategy()) {
        processor = new CreocoreLoanRepaymentScheduleTransactionProcessor();
      }

      if (transactionProcessingStrategy.isIndianRBIStrategy()) {
        processor = new RBILoanRepaymentScheduleTransactionProcessor();
      }

      if (transactionProcessingStrategy.isPrincipalInterestPenaltiesFeesOrderStrategy()) {
        processor = new PrincipalInterestPenaltyFeesOrderLoanRepaymentScheduleTransactionProcessor();
      }

      if (transactionProcessingStrategy.isInterestPrincipalPenaltiesFeesOrderStrategy()) {
        processor = new InterestPrincipalPenaltyFeesOrderLoanRepaymentScheduleTransactionProcessor();
      }
    }

    return processor;
  }
}
