package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.loan.enums.AccountingRule;
import com.lipalater.loan.domain.loan.enums.PreClosureInterestCalculationStrategy;
import com.lipalater.loan.domain.loan.enums.ProductStatus;
import com.lipalater.loan.domain.loan.enums.RescheduleStrategyMethod;
import com.lipalater.loan.domain.loan.enums.TransactionProcessingStrategyId;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.loan.product.enums.AmortizationType;
import com.lipalater.loan.dto.loan.product.enums.DaysInMonthType;
import com.lipalater.loan.dto.loan.product.enums.DaysInYearType;
import com.lipalater.loan.dto.loan.product.enums.FrequencyType;
import com.lipalater.loan.dto.loan.product.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.loan.product.enums.InterestRecalculationCompoundingMethod;
import com.lipalater.loan.dto.loan.product.enums.InterestType;
import com.lipalater.loan.dto.loan.product.enums.InterestType.RecalculationRestFrequencyType;
import java.io.Serial;
import java.math.BigDecimal;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class LoanProduct extends AuditableModel implements Entity<LoanProduct, Long> {

  @Serial
  private static final long serialVersionUID = 4783819234935444886L;

  private String name;

  private String shortName;

  private String description;

  private Long productGroupId;

  private Long fundId;

  private String currencyCode;

  private Integer digitsAfterDecimal;

  private Integer inMultiplesOf;

  private Integer installmentAmountInMultiplesOf;

  private BigDecimal principal;

  private BigDecimal minPrincipal;

  private BigDecimal maxPrincipal;

  private Integer numberOfRepayments;

  private Integer minNumberOfRepayments;

  private Integer maxNumberOfRepayments;

  private Integer repaymentEvery;

  private FrequencyType frequencyType;

  private Boolean isLinkedToFloatingInterestRates;

  private BigDecimal interestRatePerPeriod;

  private BigDecimal minInterestRatePerPeriod;

  private BigDecimal maxInterestRatePerPeriod;

  private FrequencyType interestRateFrequencyType;

  private Integer floatingRatesId;

  private BigDecimal interestRateDifferential;

  private BigDecimal minDifferentialLendingRate;

  private BigDecimal maxDifferentialLendingRate;

  private BigDecimal defaultDifferentialLendingRate;

  private Boolean isFloatingInterestRateCalculationAllowed;

  private Integer repayPrincipalEvery;

  private Integer repayInterestEvery;

  private Integer firstRepaymentOffsetPeriod;

  private Boolean allowVariableInstallments;

  private Integer minimumGap;

  private Integer maximumGap;

  private Integer graceOnPrincipalPayment;

  private Integer graceOnInterestPayment;

  private Integer graceOnInterestCharged;

  private Boolean graceOnPrincipalAndInterestPayment;

  private Boolean graceOnArrearsAgeing;

  private Boolean canUseForTopUp;

  private InterestType interestType;

  private Boolean isInterestRecalculationEnabled;

  private Boolean allowPartialPeriodInterestCalculation;

  private Boolean recalculateInterestOnArrears;

  private InterestRecalculationCompoundingMethod interestRecalculationCompoundingMethod;

  private RescheduleStrategyMethod rescheduleStrategyMethod;

  private RecalculationRestFrequencyType recalculationRestFrequencyType;

  private PreClosureInterestCalculationStrategy preClosureInterestCalculationStrategy;

  private Boolean inDuplum;

  private AmortizationType amortizationType;

  private InterestCalculationPeriodType interestCalculationPeriodType;

  private DaysInYearType daysInYearType;

  private DaysInMonthType daysInMonthType;

  private TransactionProcessingStrategyId transactionProcessingStrategyId;

  private Boolean includeInBorrowerCycle;

  private BigDecimal mandatoryGuarantee;

  private BigDecimal minimumGuaranteeFromOwnFunds;

  private BigDecimal minimumGuaranteeFromGuarantor;

  private Boolean splitInterestAmongGuarantors;

  private Boolean canAutoAllocateOverpayments;

  private Boolean autoDisburse;

  private Integer paymentTypeId;

  private String checkNumber;

  private String receiptNumber;

  private Integer restrictSavingsProductId;

  private Boolean requiresLinkedSavingsAccount;

  private Boolean requiresMandatorySavings;

  private String mandatorySavingsMethod;

  private BigDecimal mandatorySavingsPercentage;

  private AccountingRule accountingRule;

  private Integer fundSourceAccountId;

  private Integer loanPortfolioAccountId;

  private Integer transfersInSuspenseAccountId;

  private Integer interestOnLoanAccountId;

  private Integer incomeFromFeeAccountId;

  private Integer incomeFromPenaltyAccountId;

  private Integer incomeFromRecoveryAccountId;

  private Integer writeOffAccountId;

  private Integer overpaymentLiabilityAccountId;

  private Integer receivableInterestAccountId;

  private Integer receivableFeeAccountId;

  private Integer receivablePenaltyAccountId;

  private Integer interestWriteOffAccountId;

  private Integer feeWriteOffAccountId;

  private Integer penaltyWriteOffAccountId;

  private Integer suspendedInterestIncomeAccountId;

  private ProductStatus status;

  @Override
  public Long id() {
    return getId();
  }
}
