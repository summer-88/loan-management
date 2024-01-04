package com.lipalater.loan.domain.loan.account.data;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Immutable data object representing a loan transaction.
 */
public class LoanApprovalData {

  private final LocalDate approvalDate;
  private final BigDecimal approvalAmount;
  private final BigDecimal netDisbursalAmount;

  // import fields
  private LocalDate approvedOnDate;
  private String note;
  private String dateFormat;
  private String locale;
  private transient Integer rowIndex;

  private LoanApprovalData(LocalDate approvedOnDate, Integer rowIndex, String locale,
      String dateFormat) {
    this.approvedOnDate = approvedOnDate;
    this.rowIndex = rowIndex;
    this.dateFormat = dateFormat;
    this.locale = locale;
    this.note = "";
    this.approvalAmount = null;
    this.approvalDate = null;
    this.netDisbursalAmount = null;
  }

  public LoanApprovalData(final BigDecimal approvalAmount, final LocalDate approvalDate,
      final BigDecimal netDisbursalAmount) {
    this.approvalDate = approvalDate;
    this.approvalAmount = approvalAmount;
    this.netDisbursalAmount = netDisbursalAmount;
  }

  public static LoanApprovalData importInstance(LocalDate approvedOnDate, Integer rowIndex,
      String locale, String dateFormat) {
    return new LoanApprovalData(approvedOnDate, rowIndex, locale, dateFormat);
  }

  public LocalDate getApprovalDate() {
    return this.approvalDate;
  }

  public BigDecimal getApprovalAmount() {
    return this.approvalAmount;
  }

  public BigDecimal getNetDisbursalAmount() {
    return this.netDisbursalAmount;
  }

}
