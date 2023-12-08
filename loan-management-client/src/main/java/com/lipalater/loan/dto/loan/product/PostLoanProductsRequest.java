package com.lipalater.loan.dto.loan.product;

import com.lipalater.loan.dto.data.AllowAttributeOverrides;
import com.lipalater.loan.dto.loan.product.enums.LoanScheduleProcessingType;
import com.lipalater.loan.dto.loan.product.enums.LoanScheduleType;
import com.lipalater.loan.dto.loan.rate.RateDto;
import io.swagger.v3.oas.annotations.media.Schema;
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

  @Schema(example = "2075e308-d4a8-44d9-8203-f5a947b8c2f4")
  private String externalId;

  @Size(max = 4)
  @NotBlank
  @Schema(example = "LPAA")
  private String shortName;

  @Size(max = 500)
  @Schema(example = "non-interest bearing product")
  private String description;

  @Schema(example = "10 July 2022")
  private LocalDate startDate;
  @Schema(example = "10 July 2022")
  private LocalDate closeDate;


  @NotNull
  @Min(1)
  @Schema(example = "3")
  private Long fundId;

  @NotBlank
  @Schema(example = "USD")
  private String currencyCode;


  @Schema(example = "2")
  private Integer digitsAfterDecimal;
  @Schema(example = "1")
  private Integer installmentAmountInMultiplesOf;
  @Schema(example = "1")
  private Integer inMultiplesOf;

  // Terms
  @Schema(example = "5000.00")
  private BigDecimal minPrincipal;
  @Schema(example = "10000.00")
  private BigDecimal principal;
  @Schema(example = "15000.00")
  private BigDecimal maxPrincipal;

  @Schema(example = "1")
  private Integer minNumberOfRepayments;
  @Schema(example = "1")
  private Integer maxNumberOfRepayments;
  @Schema(example = "12")
  private Integer numberOfRepayments;
  @Schema(example = "[]")
  private List<Integer> principalVariationsForBorrowerCycle;
  @Schema(example = "[]")
  private List<Integer> interestRateVariationsForBorrowerCycle;
  @Schema(example = "[]")
  private List<Integer> numberOfRepaymentVariationsForBorrowerCycle;
  @Schema(example = "0")
  private BigDecimal minInterestRatePerPeriod;
  @Schema(example = "1.75")
  private BigDecimal interestRatePerPeriod;
  @Schema(example = "23.4")
  private BigDecimal maxInterestRatePerPeriod;
  @Schema(example = "1")
  private Integer repaymentEvery;
  @Schema(example = "5.5")
  private BigDecimal fixedPrincipalPercentagePerInstallment;
  @Schema(example = "true")
  private Boolean canDefineInstallmentAmount;

  // Settings
  @Schema(example = "false")
  private Boolean includeInBorrowerCycle;
  @Schema(example = "false")
  private Boolean useBorrowerCycle;
  @Schema(example = "2")
  private Long repaymentFrequencyType;
  @Schema(example = "2")
  private Integer interestRateFrequencyType;
  @Schema(example = "1")
  private Integer amortizationType;
  @Schema(example = "0")
  private Integer interestType;
  @Schema(example = "1")
  private Integer interestCalculationPeriodType;
  @Schema(example = "mifos-standard-strategy")
  private String transactionProcessingStrategyCode;
  private List<AdvancedPaymentData> paymentAllocation;
  @Schema(example = "false")
  private Boolean isLinkedToFloatingInterestRates;
  @Schema(example = "false")
  private Boolean allowVariableInstallments;
  @Schema(example = "30")
  private Integer minimumDaysBetweenDisbursalAndFirstRepayment;
  @Schema(example = "true")
  private Boolean allowApprovedDisbursedAmountsOverApplied;
  @Schema(example = "percentage")
  private String overAppliedCalculationType;
  @Schema(example = "50")
  private Integer overAppliedNumber;
  @Schema(example = "1")
  private Integer daysInMonthType;
  @Schema(example = "1")
  private Integer daysInYearType;
  @Schema(example = "true")
  private Boolean allowPartialPeriodInterestCalculation;
  @Schema(example = "179")
  private Integer overdueDaysForNPA;
  @Schema(example = "3")
  private Integer graceOnPrincipalPayment;
  @Schema(example = "3")
  private Integer graceOnInterestPayment;
  @Schema(example = "90")
  private Integer inArrearsTolerance;
  @Schema(example = "3")
  private Integer graceOnArrearsAgeing;
  @Schema(example = "false")
  private Boolean accountMovesOutOfNPAOnlyOnArrearsCompletion;
  @Schema(example = "false")
  private Boolean isEqualAmortization;
  @Schema(example = "false")
  private Boolean canUseForTopUp;
  @Schema(example = "false")
  private Boolean holdGuaranteeFunds;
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

  // Interest Recalculation
  @Schema(example = "false")
  private Boolean isInterestRecalculationEnabled;
  @Schema(example = "1")
  private Integer interestRecalculationCompoundingMethod;
  @Schema(example = "2")
  private Integer rescheduleStrategyMethod;
  @Schema(example = "1")
  private Integer preClosureInterestCalculationStrategy;
  @Schema(example = "1")
  private Integer recalculationCompoundingFrequencyType;
  @Schema(example = "50")
  private Integer recalculationRestFrequencyType;
  @Schema(example = "1")
  private Integer recalculationRestFrequencyInterval;
  @Schema(example = "1")
  private Integer recalculationCompoundingFrequencyInterval;
  @Schema(example = "1")
  private Integer recalculationCompoundingFrequencyOnDayType;

  // Accounting
  @Schema(example = "3")
  private Integer accountingRule;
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

  // Multi Disburse
  @Schema(example = "true")
  private Boolean multiDisburseLoan;
  @Schema(example = "50")
  private Integer principalThresholdForLastInstallment;
  @Schema(example = "true")
  private Boolean disallowExpectedDisbursements;
  @Schema(example = "3")
  private Integer maxTrancheCount;
  @Schema(example = "36000.00")
  private BigDecimal outstandingLoanBalance;

  private List<ChargeData> charges;
  @Schema(example = "en_GB")
  private String locale;
  @Schema(example = "dd MMMM yyyy")
  private String dateFormat;

  private AllowAttributeOverrides allowAttributeOverrides;
  private List<RateDto> rates;
  @Schema(example = "CUMULATIVE")
  private LoanScheduleType loanScheduleType;
  @Schema(example = "HORIZONTAL")
  private LoanScheduleProcessingType loanScheduleProcessingType;

  @Getter
  @Setter
  public static class ChargeData implements Serializable {

    @Serial
    private static final long serialVersionUID = 4619253776926282461L;

    @Schema(example = "1")
    private Long id;
  }

}
