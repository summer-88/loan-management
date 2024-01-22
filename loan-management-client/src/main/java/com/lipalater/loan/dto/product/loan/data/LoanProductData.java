package com.lipalater.loan.dto.product.loan.data;

import com.lipalater.loan.dto.loan.rate.data.RateData;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
import com.lipalater.loan.dto.product.charge.data.ChargeProductData;
import com.lipalater.loan.dto.product.loan.ChargeToGLAccountMapper;
import com.lipalater.loan.dto.product.loan.PaymentTypeToGLAccountMapper;
import com.lipalater.loan.dto.product.loan.enums.AccountingRuleType;
import com.lipalater.loan.dto.product.loan.enums.AmortizationType;
import com.lipalater.loan.dto.product.loan.enums.DaysInMonthType;
import com.lipalater.loan.dto.product.loan.enums.DaysInYearType;
import com.lipalater.loan.dto.product.loan.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.product.loan.enums.InterestType;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.product.loan.enums.TransactionProcessingStrategy;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoanProductData {

  private final Long id;
  private final String name;
  private final String shortName;
  private final String description;
  private final Long fundId;
  private final String fundName;
  private final boolean includeInBorrowerCycle;
  private final boolean useBorrowerCycle;
  private final LocalDate startDate;
  private final LocalDate closeDate;
  private final String status;
  private final String externalId;
  // terms
  private final CurrencyDto currency;
  private final BigDecimal principal;
  private final BigDecimal minPrincipal;
  private final BigDecimal maxPrincipal;
  private final Integer numberOfRepayments;
  private final Integer minNumberOfRepayments;
  private final Integer maxNumberOfRepayments;
  private final Integer repaymentEvery;
  private final PeriodFrequencyType repaymentFrequencyType;
  private final BigDecimal interestRatePerPeriod;
  private final BigDecimal minInterestRatePerPeriod;
  private final BigDecimal maxInterestRatePerPeriod;
  private final PeriodFrequencyType interestRateFrequencyType;
  private final BigDecimal annualInterestRate;

  private final boolean isLinkedToFloatingInterestRates;
  private final Long floatingRateId;
  private final String floatingRateName;
  private final BigDecimal interestRateDifferential;
  private final BigDecimal minDifferentialLendingRate;
  private final BigDecimal defaultDifferentialLendingRate;
  private final BigDecimal maxDifferentialLendingRate;
  private final boolean isFloatingInterestRateCalculationAllowed;

  // Variable Installments Settings
  private final boolean allowVariableInstallments;
  private final Integer minimumGap;
  private final Integer maximumGap;

  // settings
  private final AmortizationType amortizationType;
  private final InterestType interestType;
  private final InterestCalculationPeriodType interestCalculationPeriodType;
  private final Boolean allowPartialPeriodInterestCalculation;
  private final BigDecimal inArrearsTolerance;
  private final TransactionProcessingStrategy transactionProcessingStrategy;
  private final Integer graceOnPrincipalPayment;
  private final Integer recurringMoratoriumOnPrincipalPeriods;
  private final Integer graceOnInterestPayment;
  private final Integer graceOnInterestCharged;
  private final Integer graceOnArrearsAgeing;
  private final Integer overdueDaysForNPA;
  private final DaysInMonthType daysInMonthType;
  private final DaysInYearType daysInYearType;
  private final boolean isInterestRecalculationEnabled;
  private final LoanProductInterestRecalculationDetailsData interestRecalculationData;
  private final Integer minimumDaysBetweenDisbursalAndFirstRepayment;
  private final boolean canDefineInstallmentAmount;
  private final Integer installmentAmountInMultiplesOf;

  // charges
  private final Collection<ChargeProductData> charges;

  private final Collection<LoanProductBorrowerCycleVariationData> principalVariationsForBorrowerCycle;
  private final Collection<LoanProductBorrowerCycleVariationData> interestRateVariationsForBorrowerCycle;
  private final Collection<LoanProductBorrowerCycleVariationData> numberOfRepaymentVariationsForBorrowerCycle;
  // accounting
  private final AccountingRuleType accountingRule;
  private final boolean canUseForTopUp;
  private Map<String, Object> accountingMappings;
  private Collection<PaymentTypeToGLAccountMapper> paymentChannelToFundSourceMappings;
  private Collection<ChargeToGLAccountMapper> feeToIncomeAccountMappings;
  private Collection<ChargeToGLAccountMapper> penaltyToIncomeAccountMappings;

  // rates
  private final boolean isRatesEnabled;
  private final Collection<RateData> rates;

  private final Boolean multiDisburseLoan;
  private final Integer maxTrancheCount;
  private final BigDecimal outstandingLoanBalance;
  private final Boolean disallowExpectedDisbursements;
  private final Boolean allowApprovedDisbursedAmountsOverApplied;
  private final String overAppliedCalculationType;
  private final Integer overAppliedNumber;

  private final BigDecimal principalThresholdForLastInstallment;

  private final Boolean holdGuaranteeFunds;
  private final LoanProductGuaranteeData productGuaranteeData;
  private final Boolean accountMovesOutOfNPAOnlyOnArrearsCompletion;
  private LoanProductConfigurableAttributesData allowAttributeOverrides;
  private final boolean syncExpectedWithDisbursementDate;
  private final boolean isEqualAmortization;
  private final BigDecimal fixedPrincipalPercentagePerInstallment;
}
