package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.collateral.model.ClientCollateralManagement;
import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.loan.account.data.LoanCollateralManagementData;
import java.math.BigDecimal;


public class LoanCollateralManagement extends AuditableModel {

  private BigDecimal quantity;

  private LoanTransaction loanTransaction = null;

  private Loan loan;

  private boolean isReleased = false;

  private ClientCollateralManagement clientCollateralManagement;

  public LoanCollateralManagement() {

  }

  public LoanCollateralManagement(final BigDecimal quantity, final boolean isReleased) {
    this.quantity = quantity;
    this.isReleased = isReleased;
  }

  private LoanCollateralManagement(final BigDecimal quantity,
      final ClientCollateralManagement clientCollateralManagement) {
    this.clientCollateralManagement = clientCollateralManagement;
    this.quantity = quantity;
  }

  public static LoanCollateralManagement from(
      final ClientCollateralManagement clientCollateralManagement, final BigDecimal quantity) {
    return new LoanCollateralManagement(quantity, clientCollateralManagement);
  }

  public static LoanCollateralManagement fromExisting(
      final ClientCollateralManagement clientCollateralManagement,
      final BigDecimal quantity, final Loan loan, final LoanTransaction transaction,
      final Long id) {
    LoanCollateralManagement loanCollateralManagementInstance = new LoanCollateralManagement(
        quantity, clientCollateralManagement);
    loanCollateralManagementInstance.setLoan(loan);
    loanCollateralManagementInstance.setLoanTransactionData(transaction);
    loanCollateralManagementInstance.setId(id);
    return loanCollateralManagementInstance;
  }

  public void setLoan(Loan loan) {
    this.loan = loan;
  }

  public void setLoanTransactionData(final LoanTransaction loanTransaction) {
    this.loanTransaction = loanTransaction;
  }

  public void setIsReleased(final boolean isReleased) {
    this.isReleased = isReleased;
  }

  public BigDecimal getQuantity() {
    return this.quantity;
  }

  public void setQuantity(final BigDecimal quantity) {
    this.quantity = quantity;
  }

  public Loan getLoanData() {
    return this.loan;
  }

  public LoanTransaction getLoanTransaction() {
    return this.loanTransaction;
  }

  public ClientCollateralManagement getClientCollateralManagement() {
    return this.clientCollateralManagement;
  }

  public void setClientCollateralManagement(
      final ClientCollateralManagement clientCollateralManagement) {
    this.clientCollateralManagement = clientCollateralManagement;
  }

  public boolean isReleased() {
    return this.isReleased;
  }

  public LoanCollateralManagementData toCommand() {
    return new LoanCollateralManagementData(this.clientCollateralManagement.getId(),
        this.getQuantity(), null, null, getId());
  }
}
