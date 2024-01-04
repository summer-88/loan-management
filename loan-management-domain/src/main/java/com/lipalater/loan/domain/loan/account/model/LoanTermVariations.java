package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.common.model.EnumOptionData;
import com.lipalater.loan.domain.loan.account.data.LoanTermVariationsData;
import com.lipalater.loan.domain.loan.product.service.LoanEnumerations;
import com.lipalater.loan.dto.loan.enums.LoanTermVariationType;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoanTermVariations extends BaseModel {

  private Loan loan;

  private LoanTermVariationType termType;

  private LocalDate termApplicableFrom;

  private BigDecimal decimalValue;

  private LocalDate dateValue;

  private boolean isSpecificToInstallment;

  private Integer onLoanStatus;

  private Boolean isActive;

  private LoanTermVariations parent;

  public LoanTermVariations(final LoanTermVariationType termType,
      final LocalDate termApplicableFrom, final BigDecimal decimalValue,
      final LocalDate dateValue, final boolean isSpecificToInstallment, final Loan loan) {
    this.loan = loan;
    this.termApplicableFrom = termApplicableFrom;
    this.termType = termType;
    this.decimalValue = decimalValue;
    this.dateValue = dateValue;
    this.isSpecificToInstallment = isSpecificToInstallment;
    this.onLoanStatus = loan.status().getValue();
    this.isActive = true;
    this.parent = null;
  }

  public LoanTermVariations(final LoanTermVariationType termType,
      final LocalDate termApplicableFrom, final BigDecimal decimalValue,
      final LocalDate dateValue, final boolean isSpecificToInstallment, final Loan loan,
      final Integer loanStatus) {
    this.loan = loan;
    this.termApplicableFrom = termApplicableFrom;
    this.termType = termType;
    this.decimalValue = decimalValue;
    this.dateValue = dateValue;
    this.isSpecificToInstallment = isSpecificToInstallment;
    this.onLoanStatus = loanStatus;
    this.isActive = true;
    this.parent = null;
  }

  public LoanTermVariations(final LoanTermVariationType termType,
      final LocalDate termApplicableFrom, final BigDecimal decimalValue,
      final LocalDate dateValue, final boolean isSpecificToInstallment, final Loan loan,
      final Integer loanStatus,
      final Boolean isActive, final LoanTermVariations parent) {
    this.loan = loan;
    this.termApplicableFrom = termApplicableFrom;
    this.termType = termType;
    this.decimalValue = decimalValue;
    this.dateValue = dateValue;
    this.isSpecificToInstallment = isSpecificToInstallment;
    this.onLoanStatus = loanStatus;
    this.isActive = isActive;
    this.parent = parent;
  }

  protected LoanTermVariations() {

  }

  public LoanTermVariationsData toData() {
    EnumOptionData type = LoanEnumerations.loanvariationType(this.termType);
    return new LoanTermVariationsData(getId(), type, this.termApplicableFrom, this.decimalValue,
        this.dateValue,
        this.isSpecificToInstallment);
  }


  public BigDecimal getTermValue() {
    return this.decimalValue;
  }


  public LocalDate fetchDateValue() {
    return this.dateValue;
  }

  public Boolean isActive() {
    return this.isActive;
  }

  public LoanTermVariations parent() {
    return this.parent;
  }

  public void updateIsActive(final Boolean isActive) {
    this.isActive = isActive;
  }

  public void markAsInactive() {
    this.isActive = false;
  }

}
