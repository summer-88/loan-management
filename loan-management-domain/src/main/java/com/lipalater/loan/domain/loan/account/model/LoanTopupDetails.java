package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import java.math.BigDecimal;


public class LoanTopupDetails extends BaseModel {

  private Loan loan;

  private Long closureLoanId;

  private Long accountTransferDetailsId;

  private BigDecimal topupAmount;

  protected LoanTopupDetails() {
  }

  public LoanTopupDetails(final Loan loan, final Long loanIdToClose) {
    this.loan = loan;
    this.closureLoanId = loanIdToClose;
  }

  public Long getLoanIdToClose() {
    return this.closureLoanId;
  }

  public BigDecimal getTopupAmount() {
    return this.topupAmount;
  }

  public void setTopupAmount(BigDecimal topupAmount) {
    this.topupAmount = topupAmount;
  }

  public void setAccountTransferDetails(Long accountTransferDetailsId) {
    this.accountTransferDetailsId = accountTransferDetailsId;
  }

}
