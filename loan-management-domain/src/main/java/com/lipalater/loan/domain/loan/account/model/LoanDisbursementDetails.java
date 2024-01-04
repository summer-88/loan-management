package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.loan.account.data.DisbursementData;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class LoanDisbursementDetails extends AuditableModel {

  private Loan loan;

  private LocalDate expectedDisbursementDate;

  private LocalDate actualDisbursementDate;

  private BigDecimal principal;

  private BigDecimal netDisbursalAmount;

  protected LoanDisbursementDetails() {

  }

  public LoanDisbursementDetails(final LocalDate expectedDisbursementDate,
      final LocalDate actualDisbursementDate,
      final BigDecimal principal, final BigDecimal netDisbursalAmount) {
    this.expectedDisbursementDate = expectedDisbursementDate;
    this.actualDisbursementDate = actualDisbursementDate;
    this.principal = principal;
    this.netDisbursalAmount = netDisbursalAmount;
  }

  public void updateLoan(final Loan loan) {
    this.loan = loan;
  }

  @Override
  public boolean equals(final Object obj) {
    if (!(obj instanceof LoanDisbursementDetails)) {
      return false;
    }
    final LoanDisbursementDetails loanDisbursementDetails = (LoanDisbursementDetails) obj;
    if (loanDisbursementDetails.principal.equals(this.principal)
        && loanDisbursementDetails.expectedDisbursementDate.compareTo(this.expectedDisbursementDate)
        == 0 ? Boolean.TRUE
        : Boolean.FALSE) {
      return true;
    }
    return false;
  }

  @Override
  public int hashCode() {
    return Objects.hash(expectedDisbursementDate, principal);
  }

  public void copy(final LoanDisbursementDetails disbursementDetails) {
    this.principal = disbursementDetails.principal;
    this.expectedDisbursementDate = disbursementDetails.expectedDisbursementDate;
    this.actualDisbursementDate = disbursementDetails.actualDisbursementDate;
  }

  public LocalDate expectedDisbursementDate() {
    return this.expectedDisbursementDate;
  }

  public LocalDate expectedDisbursementDateAsLocalDate() {
    LocalDate expectedDisburseDate = null;
    if (this.expectedDisbursementDate != null) {
      expectedDisburseDate = this.expectedDisbursementDate;
    }
    return expectedDisburseDate;
  }

  public LocalDate actualDisbursementDate() {
    return this.actualDisbursementDate;
  }

  public BigDecimal principal() {
    return this.principal;
  }

  public void updatePrincipal(BigDecimal principal) {
    this.principal = principal;
  }

  public LocalDate getDisbursementDate() {
    return this.actualDisbursementDate;
  }

  public void updateActualDisbursementDate(LocalDate actualDisbursementDate) {
    this.actualDisbursementDate = actualDisbursementDate;
  }

  public DisbursementData toData() {
    LocalDate expectedDisburseDate = expectedDisbursementDateAsLocalDate();
    BigDecimal waivedChargeAmount = null;
    return new DisbursementData(getId(), expectedDisburseDate, this.actualDisbursementDate,
        this.principal, this.netDisbursalAmount,
        null, null, waivedChargeAmount);
  }

  public BigDecimal getNetDisbursalAmount() {
    return this.netDisbursalAmount;
  }

  public void setNetDisbursalAmount(BigDecimal netDisbursalAmount) {
    this.netDisbursalAmount = netDisbursalAmount;
  }

  public void updateExpectedDisbursementDateAndAmount(LocalDate expectedDisbursementDate,
      BigDecimal principal) {
    this.expectedDisbursementDate = expectedDisbursementDate;
    this.principal = principal;
  }

}
