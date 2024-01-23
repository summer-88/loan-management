package com.lipalater.loan.domain.loan.product.model;

import com.lipalater.loan.domain.loan.comp.AprCalculator;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.domain.loan.model.Money;
import com.lipalater.loan.dto.product.loan.enums.AmortizationType;
import com.lipalater.loan.dto.product.loan.enums.DaysInMonthType;
import com.lipalater.loan.dto.product.loan.enums.DaysInYearType;
import com.lipalater.loan.dto.product.loan.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.product.loan.enums.InterestType;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Setter
@Getter
@NoArgsConstructor
@ToString
@DynamicInsert
@DynamicUpdate
@Embeddable
public class LoanProductRelatedDetail implements Serializable {

  @Serial
  private static final long serialVersionUID = 7537043666716311220L;
  @Embedded
  private MonetaryCurrency currency;
  @Column(name = "principal_amount", scale = 6, precision = 16)
  private BigDecimal principal;
  @Column(name = "nominal_interest_rate_per_period", scale = 6, precision = 16)
  private BigDecimal nominalInterestRatePerPeriod;
  @Enumerated(EnumType.STRING)
  @Column(name = "interest_period_frequency")
  private PeriodFrequencyType interestPeriodFrequencyType;
  @Column(name = "annual_nominal_interest_rate", scale = 6, precision = 16)
  private BigDecimal annualNominalInterestRate;
  @Enumerated(EnumType.STRING)
  @Column(name = "interest_method", nullable = false)
  private InterestType interestType;
  @Enumerated(EnumType.STRING)
  @Column(name = "interest_calculated_in_period", nullable = false)
  private InterestCalculationPeriodType interestCalculationPeriodType;
  @Column(name = "allow_partial_period_interest_calculation", nullable = false)
  private boolean allowPartialPeriodInterestCalculation;
  @Column(name = "repay_every", nullable = false)
  private Integer repayEvery;
  @Enumerated(EnumType.STRING)
  @Column(name = "repayment_period_frequency", nullable = false)
  private PeriodFrequencyType repaymentPeriodFrequencyType;
  @Column(name = "number_of_repayments", nullable = false)
  private Integer numberOfRepayments;
  @Column(name = "grace_on_principal_periods")
  private Integer graceOnPrincipalPayment;
  @Column(name = "recurring_moratorium_principal_periods")
  private Integer recurringMoratoriumOnPrincipalPeriods;
  @Column(name = "grace_on_interest_periods")
  private Integer graceOnInterestPayment;
  @Column(name = "grace_interest_free_periods")
  private Integer graceOnInterestCharged;
  @Enumerated(EnumType.STRING)
  @Column(name = "amortization_method", nullable = false)
  private AmortizationType amortizationType;
  @Column(name = "in_arrears_tolerance_amount", scale = 6, precision = 19)
  private BigDecimal inArrearsTolerance;
  @Column(name = "grace_on_arrears_ageing")
  private Integer graceOnArrearsAgeing;
  @Enumerated(EnumType.STRING)
  @Column(name = "days_in_month", nullable = false)
  private DaysInMonthType daysInMonthType;
  @Enumerated(EnumType.STRING)
  @Column(name = "days_in_year", nullable = false)
  private DaysInYearType daysInYearType;
  @Column(name = "interest_recalculation_enabled")
  private boolean isInterestRecalculationEnabled;
  @Column(name = "is_equal_amortization", nullable = false)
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
        : this.nominalInterestRatePerPeriod.stripTrailingZeros();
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
