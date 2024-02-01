package com.lipalater.loan.dto.loan.account;

import com.lipalater.loan.dto.loan.enums.TransactionType;
import com.lipalater.loan.dto.product.loan.enums.LoanTransactionType;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "LoanSimpleTransactionDto")
public class LoanSimpleTransactionDto implements Serializable {

  @Serial
  private static final long serialVersionUID = 3638303120806590249L;

  private Long id;

  private LocalDate date;

  private LocalDate submittedOnDate;

  private TransactionType transactionType;

  private LoanTransactionType type;

  private BigDecimal amount;

  private Boolean isReversed;

  private BigDecimal principalPortion;

  private BigDecimal interestPortion;

  private BigDecimal feeChargesPortion;

  private BigDecimal penaltyChargesPortion;

  private BigDecimal overpaymentPortion;

  private BigDecimal unrecognizedIncomePortion;

  private BigDecimal outstandingLoanBalance;

  private BigDecimal debitAmount = BigDecimal.ZERO;

  private BigDecimal creditAmount = BigDecimal.ZERO;

  private BigDecimal balance = BigDecimal.ZERO;

  private String receiptNumber;

  private String cheque;

  private String paymentChannel;
}
