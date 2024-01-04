package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import java.math.BigDecimal;


public class LoanChargePaidBy extends AuditableModel {

  private LoanTransaction loanTransaction;

  private LoanCharge loanCharge;

  private BigDecimal amount;

  private Integer installmentNumber;

  protected LoanChargePaidBy() {

  }

  public LoanChargePaidBy(final LoanTransaction loanTransaction, final LoanCharge loanCharge,
      final BigDecimal amount,
      Integer installmentNumber) {
    this.loanTransaction = loanTransaction;
    this.loanCharge = loanCharge;
    this.amount = amount;
    this.installmentNumber = installmentNumber;
  }

  public LoanTransaction getLoanTransaction() {
    return this.loanTransaction;
  }

  public void setLoanTransaction(final LoanTransaction loanTransaction) {
    this.loanTransaction = loanTransaction;
  }

  public LoanCharge getLoanCharge() {
    return this.loanCharge;
  }

  public void setLoanCharge(final LoanCharge loanCharge) {
    this.loanCharge = loanCharge;
  }

  public BigDecimal getAmount() {
    return this.amount;
  }

  public void setAmount(final BigDecimal amount) {
    this.amount = amount;
  }

  public Integer getInstallmentNumber() {
    return this.installmentNumber;
  }
}
