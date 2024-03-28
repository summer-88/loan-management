package com.lipalater.loan.domain.loan.account.service;

import com.lipalater.loan.domain.accounting.model.PaymentDetail;
import com.lipalater.loan.domain.loan.account.data.HolidayDetailDTO;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import com.lipalater.loan.dto.product.loan.enums.LoanTransactionType;
import java.math.BigDecimal;
import java.time.LocalDate;

public interface LoanAccountDomainService {

  void recalculateAccruals(Loan loan);

  void recalculateAccruals(Loan loan, boolean isInterestCalculationHappened);

  LoanTransaction makeRepayment(LoanTransactionType repaymentTransactionType, Loan loan,
      LocalDate transactionDate, BigDecimal transactionAmount, PaymentDetail paymentDetail,
      String noteText, String txnExternalId, boolean isRecoveryRepayment, boolean isAccountTransfer,
      HolidayDetailDTO holidayDetailDto, Boolean isHolidayValidationDone,
      boolean isLoanToLoanTransfer);

  LoanTransaction makeChargePayment(Loan loan, Long chargeId, LocalDate transactionDate,
      BigDecimal transactionAmount, PaymentDetail paymentDetail, String noteText,
      String txnExternalId, Integer transactionType, Integer installmentNumber);

  void reverseTransfer(LoanTransaction loanTransaction);
}
