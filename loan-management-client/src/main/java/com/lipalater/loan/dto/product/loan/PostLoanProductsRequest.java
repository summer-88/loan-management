package com.lipalater.loan.dto.product.loan;

import com.lipalater.loan.dto.data.AllowAttributeOverrides;
import com.lipalater.loan.dto.loan.product.enums.AccountingRuleType;
import com.lipalater.loan.dto.loan.product.enums.AmortizationType;
import com.lipalater.loan.dto.loan.product.enums.DaysInMonthType;
import com.lipalater.loan.dto.loan.product.enums.DaysInYearType;
import com.lipalater.loan.dto.loan.product.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.loan.product.enums.InterestRecalculationCompoundingMethod;
import com.lipalater.loan.dto.loan.product.enums.InterestType;
import com.lipalater.loan.dto.loan.product.enums.LoanPreClosureInterestCalculationStrategy;
import com.lipalater.loan.dto.loan.product.enums.LoanRescheduleStrategyMethod;
import com.lipalater.loan.dto.loan.product.enums.LoanScheduleProcessingType;
import com.lipalater.loan.dto.loan.product.enums.LoanScheduleType;
import com.lipalater.loan.dto.loan.product.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.loan.product.enums.RecalculationFrequencyType;
import com.lipalater.loan.dto.loan.product.enums.TransactionProcessingStrategy;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostLoanProductsRequest")
public class PostLoanProductsRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = -7712358567049996127L;

  @Size(max = 100)
  @NotBlank
  @Schema(example = "LP Accrual Accounting")
  private String name;

  @Size(max = 4)
  @NotBlank
  @Schema(example = "LPAA")
  private String shortName;

  @Min(1)
  private Long productGroupId;

  @Size(max = 500)
  @Schema(example = "non-interest bearing product")
  private String description;

  @Schema(example = "2024-01-01")
  private LocalDate startDate;
  @Schema(example = "2034-01-01")
  private LocalDate closeDate;

  private String externalId;

  @NotNull
  @Min(1)
  @Schema(example = "3")
  private Long fundId;
  @Size(max = 3)
  @NotBlank
  @Schema(example = "KES")
  private String currencyCode;
  @Min(0)
  @Max(6)
  @NotNull
  @Schema(example = "2")
  private Integer digitsAfterDecimal;

  @Min(0)
  @Schema(example = "1")
  private Integer installmentAmountInMultiplesOf;

  @Schema(example = "1")
  private Integer inMultiplesOf;

  // Terms
  @Min(0)
  @NotNull
  @Schema(example = "5000.00")
  private BigDecimal minPrincipal;
  @Min(0)
  @NotNull
  @Schema(example = "10000.00")
  private BigDecimal principal;
  @Min(0)
  @NotNull
  @Schema(example = "15000.00")
  private BigDecimal maxPrincipal;

  @Min(1)
  @NotNull
  @Schema(example = "1")
  private Integer minNumberOfRepayments;
  @Min(1)
  @NotNull
  @Schema(example = "1")
  private Integer maxNumberOfRepayments;
  @Min(1)
  @NotNull
  @Schema(example = "12")
  private Integer numberOfRepayments;
  @Schema(example = "[]")
  private List<LoanProductBorrowerCycleVariationDTO> principalVariationsForBorrowerCycle;
  @Schema(example = "[]")
  private List<LoanProductBorrowerCycleVariationDTO> interestRateVariationsForBorrowerCycle;
  @Schema(example = "[]")
  private List<LoanProductBorrowerCycleVariationDTO> numberOfRepaymentVariationsForBorrowerCycle;
  @Min(0)
  @NotNull
  @Schema(example = "0")
  private BigDecimal minInterestRatePerPeriod;
  @Min(0)
  @NotNull
  @Schema(example = "1.75")
  private BigDecimal interestRatePerPeriod;
  @Min(0)
  @NotNull
  @Schema(example = "23.4")
  private BigDecimal maxInterestRatePerPeriod;
  @Min(1)
  @NotNull
  @Schema(example = "1")
  private Integer repaymentEvery;
  @NotNull
  @Schema(example = "MONTHS")
  private PeriodFrequencyType repaymentFrequencyType;
  @Schema(example = "5.5")
  private BigDecimal fixedPrincipalPercentagePerInstallment;
  @Schema(example = "false")
  private boolean canDefineInstallmentAmount;

  // Settings
  @Schema(example = "false")
  private boolean includeInBorrowerCycle;
  @Schema(example = "false")
  private boolean useBorrowerCycle;
  @Schema(example = "MONTHS")
  private PeriodFrequencyType interestRateFrequencyType;
  @Schema(example = "1")
  private Long floatingRatesId;
  @Schema(example = "1")
  private BigDecimal interestRateDifferential;
  @Schema(example = "1")
  private BigDecimal minDifferentialLendingRate;
  @Schema(example = "1")
  private BigDecimal maxDifferentialLendingRate;
  @Schema(example = "1")
  private BigDecimal defaultDifferentialLendingRate;
  @Schema(example = "false")
  private Boolean isFloatingInterestRateCalculationAllowed;
  @NotNull
  @Schema(example = "EQUAL_INSTALLMENTS")
  private AmortizationType amortizationType;
  @NotNull
  @Schema(example = "FLAT")
  private InterestType interestType;
  @NotNull
  @Schema(example = "SAME_AS_REPAYMENT_PERIOD")
  private InterestCalculationPeriodType interestCalculationPeriodType;
  @NotNull
  @Schema(example = "PENALTIES_FEES_INTEREST_PRINCIPAL")
  private TransactionProcessingStrategy transactionProcessingStrategy;
  @Schema(example = "false")
  private Boolean isLinkedToFloatingInterestRates;
  @Schema(example = "false")
  private Boolean allowVariableInstallments;
  @Schema(example = "1")
  private Integer minimumGap;
  @Schema(example = "1")
  private Integer maximumGap;
  @Min(1)
  @Schema(example = "30")
  private Integer minimumDaysBetweenDisbursalAndFirstRepayment;
  @Schema(example = "false")
  private boolean allowApprovedDisbursedAmountsOverApplied;
  @Schema(example = "percentage")
  private String overAppliedCalculationType;
  @Schema(example = "50")
  private Integer overAppliedNumber;
  @NotNull
  @Schema(example = "ACTUAL")
  private DaysInMonthType daysInMonthType;
  @NotNull
  @Schema(example = "ACTUAL")
  private DaysInYearType daysInYearType;
  @Schema(example = "true")
  private boolean allowPartialPeriodInterestCalculation;
  @Min(0)
  @Schema(example = "90")
  private Integer overdueDaysForNPA;
  @Min(0)
  @Schema(example = "3")
  private Integer graceOnPrincipalPayment;
  @Min(0)
  @Schema(example = "3")
  private Integer graceOnInterestPayment;
  @Min(0)
  @Schema(example = "3")
  private Integer graceOnInterestCharged;
  @Min(0)
  @Schema(example = "90")
  private BigDecimal inArrearsTolerance;
  @Min(0)
  @Schema(example = "3")
  private Integer graceOnArrearsAgeing;
  @NotNull
  @Schema(example = "false")
  private boolean accountMovesOutOfNPAOnlyOnArrearsCompletion;
  @Schema(example = "false")
  private boolean isEqualAmortization;
  @Schema(example = "false")
  private boolean canUseForTopUp;
  @Schema(example = "false")
  private boolean holdGuaranteeFunds;
  @Schema(example = "10")
  private BigDecimal mandatoryGuarantee;
  @Schema(example = "10")
  private BigDecimal minimumGuaranteeFromOwnFunds;
  @Schema(example = "10")
  private BigDecimal minimumGuaranteeFromGuarantor;
  @Schema(example = "1")
  private Long delinquencyBucketId;
  @Schema(example = "false")
  private Boolean enableInstallmentLevelDelinquency;
  @Schema(example = "3")
  private Integer dueDaysForRepaymentEvent;
  @Schema(example = "3")
  private Integer overDueDaysForRepaymentEvent;
  @Schema(example = "false")
  private Boolean enableDownPayment;
  @Schema(example = "5.5")
  private BigDecimal disbursedAmountPercentageForDownPayment;
  @Schema(example = "false")
  private Boolean enableAutoRepaymentForDownPayment;
  @Schema(example = "1")
  private Integer repaymentStartDateType;
  @Schema(example = "false")
  private Boolean disableScheduleExtensionForDownPayment;
  @Schema(example = "false")
  private boolean syncExpectedWithDisbursementDate;

  // Interest Recalculation
  @NotNull
  @Schema(example = "false")
  private Boolean isInterestRecalculationEnabled;
  @NotNull
  @Schema(example = "INTEREST")
  private InterestRecalculationCompoundingMethod interestRecalculationCompoundingMethod;
  @NotNull
  @Schema(example = "RESCHEDULE_NEXT_REPAYMENTS")
  private LoanRescheduleStrategyMethod rescheduleStrategyMethod;
  @Schema(example = "1")
  private LoanPreClosureInterestCalculationStrategy preClosureInterestCalculationStrategy;
  @Schema(example = "SAME_AS_REPAYMENT_PERIOD")
  private RecalculationFrequencyType recalculationCompoundingFrequencyType;
  @NotNull
  @Schema(example = "SAME_AS_REPAYMENT_PERIOD")
  private RecalculationFrequencyType recalculationRestFrequencyType;

  private Integer recalculationCompoundingFrequencyNthDayType;

  private Integer recalculationCompoundingFrequencyDayOfWeekType;
  @Schema(example = "1")
  private Integer recalculationRestFrequencyInterval;
  @Schema(example = "50")
  private Integer recalculationRestFrequencyNthDayType;
  @Min(1)
  @Max(28)
  @Schema(example = "1")
  private Integer recalculationRestFrequencyOnDayType;
  @Schema(example = "1")
  private Integer recalculationRestFrequencyDayOfWeekType;
  @Schema(example = "1")
  private Integer recalculationCompoundingFrequencyInterval;
  @Min(1)
  @Max(28)
  @Schema(example = "1")
  private Integer recalculationCompoundingFrequencyOnDayType;
  @NotNull
  @Schema(example = "false")
  private Boolean isArrearsBasedOnOriginalSchedule;
  @Schema(example = "false")
  private Boolean allowCompoundingOnEod;
  @NotNull
  @Schema(example = "false")
  private Boolean isCompoundingToBePostedAsTransaction;

  // Accounting
  @Schema(example = "ACCRUAL_PERIODIC")
  private AccountingRuleType accountingRule;
  @Schema(example = "4")
  private Long fundSourceAccountId;
  @Schema(example = "8")
  private Long loanPortfolioAccountId;
  @Schema(example = "9")
  private Long receivableInterestAccountId;
  @Schema(example = "11")
  private Long receivableFeeAccountId;
  @Schema(example = "10")
  private Long receivablePenaltyAccountId;
  @Schema(example = "34")
  private Long interestOnLoanAccountId;
  @Schema(example = "37")
  private Long incomeFromFeeAccountId;
  @Schema(example = "35")
  private Long incomeFromPenaltyAccountId;
  @Schema(example = "2")
  private Long overpaymentLiabilityAccountId;
  @Schema(example = "41")
  private Long writeOffAccountId;
  @Schema(example = "5")
  private Long transfersInSuspenseAccountId;
  @Schema(example = "15")
  private Long incomeFromRecoveryAccountId;
  @Schema(example = "48")
  private Long goodwillCreditAccountId;
  @Schema(example = "20")
  private Long incomeFromChargeOffInterestAccountId;
  @Schema(example = "11")
  private Long incomeFromChargeOffFeesAccountId;
  @Schema(example = "12")
  private Long chargeOffExpenseAccountId;
  @Schema(example = "13")
  private Long chargeOffFraudExpenseAccountId;
  @Schema(example = "11")
  private Long incomeFromChargeOffPenaltyAccountId;
  @Schema(example = "20")
  private Long incomeFromGoodwillCreditInterestAccountId;
  @Schema(example = "11")
  private Long incomeFromGoodwillCreditFeesAccountId;
  @Schema(example = "11")
  private Long incomeFromGoodwillCreditPenaltyAccountId;
  private List<PaymentTypeToGLAccountMapper> paymentChannelToFundSourceMappings;
  private List<ChargeToGLAccountMapper> feeToIncomeAccountMappings;
  private List<ChargeToGLAccountMapper> penaltyToIncomeAccountMappings;

  // Multi Disburse
  @Schema(example = "true")
  private boolean multiDisburseLoan;
  @Schema(example = "50")
  private BigDecimal principalThresholdForLastInstallment;
  @Schema(example = "true")
  private boolean disallowExpectedDisbursements;
  @Schema(example = "3")
  private Integer maxTrancheCount;
  @Schema(example = "36000.00")
  private BigDecimal outstandingLoanBalance;

  private List<Long> charges;

  private AllowAttributeOverrides allowAttributeOverrides;
  private List<Long> rates;
  @Schema(example = "CUMULATIVE")
  private LoanScheduleType loanScheduleType;
  @Schema(example = "HORIZONTAL")
  private LoanScheduleProcessingType loanScheduleProcessingType;

}
