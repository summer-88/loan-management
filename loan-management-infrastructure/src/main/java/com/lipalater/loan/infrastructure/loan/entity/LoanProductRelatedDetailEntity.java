package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.dto.loan.product.enums.AmortizationType;
import com.lipalater.loan.dto.loan.product.enums.DaysInMonthType;
import com.lipalater.loan.dto.loan.product.enums.DaysInYearType;
import com.lipalater.loan.dto.loan.product.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.loan.product.enums.InterestType;
import com.lipalater.loan.dto.loan.product.enums.PeriodFrequencyType;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Embeddable
public class LoanProductRelatedDetailEntity implements Serializable {

  @Serial
  private static final long serialVersionUID = -3948493805429002525L;

  @Embedded
  private MonetaryCurrencyEntity currency;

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

}
