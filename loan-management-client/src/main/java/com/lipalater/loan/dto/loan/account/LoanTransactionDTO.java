package com.lipalater.loan.dto.loan.account;

import com.lipalater.loan.dto.loan.enums.LoanTransactionEnumData;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@Getter
public class LoanTransactionDTO {

  private final Long officeId;
  private final Long paymentTypeId;
  private final Long paymentDetailId;
  private final String transactionId;
  private final LocalDate transactionDate;
  private final LoanTransactionEnumData transactionType;

  private final BigDecimal amount;

  /*** Breakup of amounts in case of repayments **/
  private final BigDecimal principal;
  private final BigDecimal interest;
  private final BigDecimal fees;
  private final BigDecimal penalties;
  private final BigDecimal overPayment;

  /*** Boolean values determines if the transaction is reversed ***/
  private final boolean reversed;

  /**
   * Breakdowns of fees and penalties this Transaction pays
   **/
  private final List<ChargePaymentDTO> penaltyPayments;
  private final List<ChargePaymentDTO> feePayments;

  private final boolean isAccountTransfer;

  @Setter
  private boolean isLoanToLoanTransfer;
}
