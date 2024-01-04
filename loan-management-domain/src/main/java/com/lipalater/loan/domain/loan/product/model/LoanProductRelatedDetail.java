package com.lipalater.loan.domain.loan.product.model;

import com.lipalater.loan.domain.loan.comp.AprCalculator;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.domain.loan.model.Money;
import com.lipalater.loan.dto.loan.product.enums.AmortizationType;
import com.lipalater.loan.dto.loan.product.enums.DaysInMonthType;
import com.lipalater.loan.dto.loan.product.enums.DaysInYearType;
import com.lipalater.loan.dto.loan.product.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.loan.product.enums.InterestType;
import com.lipalater.loan.dto.loan.product.enums.PeriodFrequencyType;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class LoanProductRelatedDetail implements Serializable {

  @Serial
  private static final long serialVersionUID = 7537043666716311220L;

  private MonetaryCurrency currency;

  private BigDecimal principal;

  private BigDecimal nominalInterestRatePerPeriod;

  private PeriodFrequencyType interestPeriodFrequencyType;

  private BigDecimal annualNominalInterestRate;

  private InterestType interestType;

  private InterestCalculationPeriodType interestCalculationPeriodType;

  private boolean allowPartialPeriodInterestCalculation;

  private Integer repayEvery;

  private PeriodFrequencyType repaymentPeriodFrequencyType;

  private Integer numberOfRepayments;

  private Integer graceOnPrincipalPayment;

  private Integer recurringMoratoriumOnPrincipalPeriods;

  private Integer graceOnInterestPayment;

  private Integer graceOnInterestCharged;

  private AmortizationType amortizationType;

  private BigDecimal inArrearsTolerance;

  private Integer graceOnArrearsAgeing;

  private DaysInMonthType daysInMonthType;

  private DaysInYearType daysInYearType;

  private boolean isInterestRecalculationEnabled;

  private boolean isEqualAmortization = false;

  public LoanProductRelatedDetail(final MonetaryCurrency currency,
      final BigDecimal defaultPrincipal,
      final BigDecimal defaultNominalInterestRatePerPeriod,
      final PeriodFrequencyType interestPeriodFrequencyType,
      final BigDecimal defaultAnnualNominalInterestRate, final InterestType interestType,
      final InterestCalculationPeriodType interestCalculationPeriodType,
      final boolean allowPartialPeriodInterestCalculation,
      final Integer repayEvery, final PeriodFrequencyType repaymentFrequencyType,
      final Integer defaultNumberOfRepayments,
      final Integer graceOnPrincipalPayment, final Integer recurringMoratoriumOnPrincipalPeriods,
      final Integer graceOnInterestPayment, final Integer graceOnInterestCharged,
      final AmortizationType amortizationType,
      final BigDecimal inArrearsTolerance, final Integer graceOnArrearsAgeing,
      final DaysInMonthType daysInMonthType,
      final DaysInYearType daysInYearType, final boolean isInterestRecalculationEnabled,
      final boolean isEqualAmortization) {
    this.currency = currency;
    this.principal = defaultPrincipal;
    this.nominalInterestRatePerPeriod = defaultNominalInterestRatePerPeriod;
    this.interestPeriodFrequencyType = interestPeriodFrequencyType;
    this.annualNominalInterestRate = defaultAnnualNominalInterestRate;
    this.interestType = interestType;
    this.interestCalculationPeriodType = interestCalculationPeriodType;
    this.allowPartialPeriodInterestCalculation = allowPartialPeriodInterestCalculation;
    this.repayEvery = repayEvery;
    this.repaymentPeriodFrequencyType = repaymentFrequencyType;
    this.numberOfRepayments = defaultNumberOfRepayments;
    this.graceOnPrincipalPayment = defaultToNullIfZero(graceOnPrincipalPayment);
    this.recurringMoratoriumOnPrincipalPeriods = recurringMoratoriumOnPrincipalPeriods;
    this.graceOnInterestPayment = defaultToNullIfZero(graceOnInterestPayment);
    this.graceOnInterestCharged = defaultToNullIfZero(graceOnInterestCharged);
    this.amortizationType = amortizationType;
    if (inArrearsTolerance != null && BigDecimal.ZERO.compareTo(inArrearsTolerance) == 0) {
      this.inArrearsTolerance = null;
    } else {
      this.inArrearsTolerance = inArrearsTolerance;
    }
    this.graceOnArrearsAgeing = graceOnArrearsAgeing;
    this.daysInMonthType = daysInMonthType;
    this.daysInYearType = daysInYearType;
    this.isInterestRecalculationEnabled = isInterestRecalculationEnabled;
    this.isEqualAmortization = isEqualAmortization;
  }

  public static LoanProductRelatedDetail createFrom(final MonetaryCurrency currency,
      final BigDecimal principal,
      final BigDecimal nominalInterestRatePerPeriod,
      final PeriodFrequencyType interestRatePeriodFrequencyType,
      final BigDecimal nominalAnnualInterestRate, final InterestType interestType,
      final InterestCalculationPeriodType interestCalculationPeriodType,
      final boolean allowPartialPeriodInterestCalculation,
      final Integer repaymentEvery, final PeriodFrequencyType repaymentPeriodFrequencyType,
      final Integer numberOfRepayments,
      final Integer graceOnPrincipalPayment, final Integer recurringMoratoriumOnPrincipalPeriods,
      final Integer graceOnInterestPayment, final Integer graceOnInterestCharged,
      final AmortizationType amortizationType,
      final BigDecimal inArrearsTolerance, final Integer graceOnArrearsAgeing,
      final DaysInMonthType daysInMonthType,
      final DaysInYearType daysInYearType, final boolean isInterestRecalculationEnabled,
      final boolean isEqualAmortization) {

    return new LoanProductRelatedDetail(currency, principal, nominalInterestRatePerPeriod,
        interestRatePeriodFrequencyType,
        nominalAnnualInterestRate, interestType, interestCalculationPeriodType,
        allowPartialPeriodInterestCalculation,
        repaymentEvery, repaymentPeriodFrequencyType, numberOfRepayments, graceOnPrincipalPayment,
        recurringMoratoriumOnPrincipalPeriods, graceOnInterestPayment, graceOnInterestCharged,
        amortizationType,
        inArrearsTolerance, graceOnArrearsAgeing, daysInMonthType, daysInYearType,
        isInterestRecalculationEnabled,
        isEqualAmortization);
  }

  private Integer defaultToNullIfZero(final Integer value) {
    Integer defaultTo = value;
    if (Integer.valueOf(0).equals(value)) {
      defaultTo = null;
    }
    return defaultTo;
  }

  public MonetaryCurrency getCurrency() {
    return this.currency.copy();
  }

  public Money getPrincipalMoney() {
    return Money.of(this.currency, this.principal);
  }

  public Money getInArrearsToleranceMoney() {
    return Money.of(this.currency, this.inArrearsTolerance);
  }

  public BigDecimal getNominalInterestRatePerPeriod() {
    return this.nominalInterestRatePerPeriod == null ? null
        : BigDecimal.valueOf(
            Double.parseDouble(this.nominalInterestRatePerPeriod.stripTrailingZeros().toString()));
  }

  public PeriodFrequencyType getInterestPeriodFrequencyType() {
    return this.interestPeriodFrequencyType == null ? PeriodFrequencyType.INVALID
        : this.interestPeriodFrequencyType;
  }


  public BigDecimal getAnnualNominalInterestRate() {
    return this.annualNominalInterestRate == null ? null
        : this.annualNominalInterestRate.stripTrailingZeros();
  }


  private Integer defaultToZeroIfNull(final Integer value) {
    Integer result = value;
    if (value == null) {
      result = 0;
    }
    return result;
  }

  private void updateInterestRateDerivedFields(final AprCalculator aprCalculator) {
    this.annualNominalInterestRate = aprCalculator.calculateFrom(this.interestPeriodFrequencyType,
        this.nominalInterestRatePerPeriod,
        this.numberOfRepayments, this.repayEvery, this.repaymentPeriodFrequencyType);

  }

  public boolean hasCurrencyCodeOf(final String currencyCode) {
    return this.currency.getCode().equalsIgnoreCase(currencyCode);
  }

  public void updateInterestPeriodFrequencyType(
      final PeriodFrequencyType interestPeriodFrequencyType) {
    this.interestPeriodFrequencyType = interestPeriodFrequencyType;
  }


  public Integer getGraceOnDueDate() {
    return this.graceOnArrearsAgeing;
  }

  public DaysInMonthType fetchDaysInMonthType() {
    return this.daysInMonthType;
  }

  public DaysInYearType fetchDaysInYearType() {
    return this.daysInYearType;
  }

  public boolean isInterestRecalculationEnabled() {
    return this.isInterestRecalculationEnabled;
  }

  public void updateIsInterestRecalculationEnabled(final boolean isInterestRecalculationEnabled) {
    this.isInterestRecalculationEnabled = isInterestRecalculationEnabled;
  }

  public void updateNumberOfRepayments(Integer numberOfRepayments) {
    this.numberOfRepayments = numberOfRepayments;
  }

  public BigDecimal getArrearsTolerance() {
    return this.inArrearsTolerance;
  }

  public void updateForFloatingInterestRates() {
    this.nominalInterestRatePerPeriod = null;
    this.interestPeriodFrequencyType = PeriodFrequencyType.INVALID;
    this.annualNominalInterestRate = null;
  }


  public boolean isEqualAmortization() {
    return isEqualAmortization;
  }

  public void setEqualAmortization(boolean isEqualAmortization) {
    this.isEqualAmortization = isEqualAmortization;
  }

  public void validateRepaymentPeriodWithGraceSettings() {
  }

}
