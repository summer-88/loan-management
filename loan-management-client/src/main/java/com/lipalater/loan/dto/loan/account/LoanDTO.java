package com.lipalater.loan.dto.loan.account;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
public class LoanDTO {

  private final boolean upfrontAccrualBasedAccountingEnabled;
  private final boolean periodicAccrualBasedAccountingEnabled;
  @Setter
  private Long loanId;
  @Setter
  private Long loanProductId;
  @Setter
  private Long officeId;
  @Setter
  private String currencyCode;
  @Setter
  private boolean cashBasedAccountingEnabled;
  @Setter
  private List<LoanTransactionDTO> newLoanTransactions;
}
