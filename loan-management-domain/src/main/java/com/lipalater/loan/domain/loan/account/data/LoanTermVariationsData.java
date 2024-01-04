package com.lipalater.loan.domain.loan.account.data;

import com.lipalater.loan.domain.common.model.EnumOptionData;
import com.lipalater.loan.dto.loan.enums.LoanTermVariationType;
import java.math.BigDecimal;
import java.time.LocalDate;


public class LoanTermVariationsData implements Comparable<LoanTermVariationsData> {

  @SuppressWarnings("unused")
  private final Long id;
  private final EnumOptionData termType;
  private final BigDecimal decimalValue;
  private final LocalDate dateValue;
  private final boolean isSpecificToInstallment;
  private LocalDate termVariationApplicableFrom;
  private Boolean isProcessed;

  public LoanTermVariationsData(final Long id, final EnumOptionData termType,
      final LocalDate termVariationApplicableFrom,
      final BigDecimal decimalValue, final LocalDate dateValue,
      final boolean isSpecificToInstallment) {
    this.id = id;
    this.termType = termType;
    this.termVariationApplicableFrom = termVariationApplicableFrom;
    this.decimalValue = decimalValue;
    this.dateValue = dateValue;
    this.isSpecificToInstallment = isSpecificToInstallment;
  }

  public LoanTermVariationsData(final EnumOptionData termType,
      final LocalDate termVariationApplicableFrom, final BigDecimal decimalValue,
      LocalDate dateValue, final boolean isSpecificToInstallment) {
    this.id = null;
    this.termType = termType;
    this.termVariationApplicableFrom = termVariationApplicableFrom;
    this.decimalValue = decimalValue;
    this.dateValue = dateValue;
    this.isSpecificToInstallment = isSpecificToInstallment;
  }

  public EnumOptionData getTermType() {
    return this.termType;
  }

  public LoanTermVariationType getTermVariationType() {
    return LoanTermVariationType.fromInt(this.termType.getId().intValue());
  }

  public LocalDate getTermApplicableFrom() {
    return this.termVariationApplicableFrom;
  }

  public BigDecimal getDecimalValue() {
    return this.decimalValue;
  }

  public boolean isApplicable(final LocalDate fromDate, final LocalDate dueDate) {
    return occursOnDayFromAndUpTo(fromDate, dueDate, this.termVariationApplicableFrom);
  }

  private boolean occursOnDayFromAndUpTo(final LocalDate fromNotInclusive,
      final LocalDate upToInclusive, final LocalDate target) {
    return target != null && target.isAfter(fromNotInclusive) && !target.isAfter(upToInclusive);
  }

  public boolean isApplicable(final LocalDate fromDate) {
    return occursBefore(fromDate, this.termVariationApplicableFrom);
  }

  private boolean occursBefore(final LocalDate date, final LocalDate target) {
    return target != null && !target.isAfter(date);
  }

  public LocalDate getDateValue() {
    return this.dateValue;
  }

  public boolean isSpecificToInstallment() {
    return this.isSpecificToInstallment;
  }

  public Boolean isProcessed() {
    return this.isProcessed == null ? false : this.isProcessed;
  }

  public void setProcessed(Boolean isProcessed) {
    this.isProcessed = isProcessed;
  }

  @Override
  public int compareTo(LoanTermVariationsData o) {
    int comparison = getTermApplicableFrom().compareTo(o.getTermApplicableFrom());
    if (comparison == 0) {
      if (o.getTermVariationType().isDueDateVariation() || o.getTermVariationType()
          .isInsertInstallment()) {
        comparison = 1;
      }
    }
    return comparison;
  }

  public void setApplicableFromDate(final LocalDate applicableFromDate) {
    this.termVariationApplicableFrom = applicableFromDate;
  }

}
