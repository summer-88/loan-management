package com.lipalater.loan.domain.loan.product.model;

import static org.springframework.util.StringUtils.hasText;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.domain.exception.LoanProductGeneralRuleException;
import com.lipalater.loan.domain.loan.comp.AprCalculator;
import com.lipalater.loan.domain.loan.constant.LoanProductConstants;
import com.lipalater.loan.domain.loan.model.FloatingRate;
import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.domain.loan.model.Money;
import com.lipalater.loan.domain.loan.model.ProductGroup;
import com.lipalater.loan.domain.loan.model.Rate;
import com.lipalater.loan.dto.product.loan.FloatingRateDTO;
import com.lipalater.loan.dto.product.loan.PostLoanProductsRequest;
import com.lipalater.loan.dto.product.loan.PutLoanProductsRequest;
import com.lipalater.loan.dto.product.loan.data.FloatingRatePeriodData;
import com.lipalater.loan.dto.product.loan.enums.AccountingRuleType;
import com.lipalater.loan.dto.product.loan.enums.AmortizationType;
import com.lipalater.loan.dto.product.loan.enums.DaysInMonthType;
import com.lipalater.loan.dto.product.loan.enums.DaysInYearType;
import com.lipalater.loan.dto.product.loan.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.product.loan.enums.InterestType;
import com.lipalater.loan.dto.product.loan.enums.LoanPreClosureInterestCalculationStrategy;
import com.lipalater.loan.dto.product.loan.enums.LoanProductParamType;
import com.lipalater.loan.dto.product.loan.enums.LoanProductValueConditionType;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.product.loan.enums.TransactionProcessingStrategy;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_product_loan", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"name"}, name = "unq_name"),
    @UniqueConstraint(columnNames = {"external_id"}, name = "external_id_UNIQUE"),
    @UniqueConstraint(columnNames = {"short_name"}, name = "unq_short_name")})
public class LoanProduct extends AuditableEntity<LoanProduct> {

  @Serial
  private static final long serialVersionUID = -8540762852216402318L;
  @Size(max = 128)
  @NotBlank
  @Column(name = "name", nullable = false, unique = true, length = 128)
  private String name;
  @Size(max = 32)
  @NotBlank
  @Column(name = "short_name", nullable = false, unique = true, length = 32)
  private String shortName;
  @Size(max = 512)
  @Column(name = "description", length = 512)
  private String description;
  @Size(max = 128)
  @Column(name = "external_id", unique = true, length = 128)
  private String externalId;
  @Embedded
  private LoanProductRelatedDetail loanProductRelatedDetail;
  @Embedded
  private LoanProductMinMaxConstraints loanProductMinMaxConstraints;
  @Embedded
  private LoanProductTrancheDetails loanProductTrancheDetails;
  @Column(name = "overdue_days_for_npa", nullable = true)
  private Integer overdueDaysForNPA;
  @Column(name = "min_days_between_disbursal_and_first_repayment", nullable = true)
  private Integer minimumDaysBetweenDisbursalAndFirstRepayment;

  @Column(name = "instalment_amount_in_multiples_of")
  private Integer installmentAmountInMultiplesOf;

  @Column(name = "over_applied_number")
  private Integer overAppliedNumber;

  @Column(name = "start_date")
  private LocalDate startDate;

  @Column(name = "close_date")
  private LocalDate closeDate;

  @Column(name = "principal_threshold_for_last_installment", scale = 6, precision = 10, nullable = false)
  private BigDecimal principalThresholdForLastInstallment;

  @Column(name = "fixed_principal_percentage_per_installment", scale = 2, precision = 5)
  private BigDecimal fixedPrincipalPercentagePerInstallment;

  @Enumerated(EnumType.STRING)
  @Column(name = "loan_transaction_strategy", nullable = false)
  private TransactionProcessingStrategy transactionProcessingStrategy;

  @Enumerated(EnumType.STRING)
  @Column(name = "accounting_rule", length = 32)
  private AccountingRuleType accountingRule;

  @Column(name = "hold_guarantee_funds")
  private Boolean holdGuaranteeFunds;

  @Column(name = "account_moves_out_of_npa_only_on_arrears_completion")
  private Boolean accountMovesOutOfNPAOnlyOnArrearsCompletion;

  @Column(name = "can_define_fixed_emi_amount")
  private Boolean canDefineInstallmentAmount;

  @Column(name = "allow_variable_installments", nullable = false)
  private Boolean allowVariableInstallments;

  @Column(name = "sync_expected_with_disbursement_date")
  private Boolean syncExpectedWithDisbursementDate;

  @Column(name = "can_use_for_top_up", nullable = false)
  private Boolean canUseForTopUp = false;

  @Column(name = "disallow_expected_disbursements", nullable = false)
  private boolean disallowExpectedDisbursements;

  @Column(name = "allow_approved_disbursed_amounts_over_applied", nullable = false)
  private boolean allowApprovedDisbursedAmountsOverApplied;

  @Column(name = "include_in_borrower_cycle")
  private boolean includeInBorrowerCycle;

  @Column(name = "use_borrower_cycle")
  private boolean useBorrowerCycle;

  @Column(name = "is_linked_to_floating_interest_rates", nullable = false)
  private boolean isLinkedToFloatingInterestRate;

  @Column(name = "over_applied_calculation_type")
  private String overAppliedCalculationType;

  @ManyToOne
  @JoinColumn(name = "fund_id")
  private Fund fund;

  @ManyToOne
  @JoinColumn(name = "product_group_id")
  private ProductGroup productGroup;

  @OneToOne(cascade = CascadeType.ALL, mappedBy = "loanProduct", orphanRemoval = true, fetch = FetchType.EAGER)
  private LoanProductInterestRecalculationDetails loanProductInterestRecalculationDetails;

  @OneToOne(cascade = CascadeType.ALL, mappedBy = "loanProduct", orphanRemoval = true, fetch = FetchType.EAGER)
  private LoanProductGuaranteeDetails loanProductGuaranteeDetails;

  @OneToOne(cascade = CascadeType.ALL, mappedBy = "loanProduct", orphanRemoval = true)
  private LoanProductConfigurableAttributes loanConfigurableAttributes;

  @OneToOne(cascade = CascadeType.ALL, mappedBy = "loanProduct", orphanRemoval = true, fetch = FetchType.EAGER)
  private LoanProductFloatingRates floatingRates;

  @OneToOne(cascade = CascadeType.ALL, mappedBy = "loanProduct", orphanRemoval = true, fetch = FetchType.EAGER)
  private LoanProductVariableInstallmentConfig variableInstallmentConfig;

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "loanProduct", orphanRemoval = true, fetch = FetchType.EAGER)
  private Set<LoanProductBorrowerCycleVariations> borrowerCycleVariations = new HashSet<>();

  @ManyToMany(fetch = FetchType.LAZY)
  @JoinTable(name = "m_product_loan_related_rate", joinColumns = @JoinColumn(name = "loan_product_id"), inverseJoinColumns = @JoinColumn(name = "rate_id"))
  private List<Rate> rates;

  @ManyToMany
  @JoinTable(name = "m_product_loan_related_charge", joinColumns = @JoinColumn(name = "loan_product_id"), inverseJoinColumns = @JoinColumn(name = "charge_product_id"))
  private List<ChargeProduct> charges = new ArrayList<>();

  public LoanProduct() {
    this.loanProductRelatedDetail = null;
    this.loanProductMinMaxConstraints = null;
  }

  public LoanProduct(final Fund fund,
      final TransactionProcessingStrategy transactionProcessingStrategy, final String name,
      final String shortName, final ProductGroup productGroup, final String description,
      final MonetaryCurrency currency,
      final BigDecimal defaultPrincipal,
      final BigDecimal defaultMinPrincipal, final BigDecimal defaultMaxPrincipal,
      final BigDecimal defaultNominalInterestRatePerPeriod,
      final BigDecimal defaultMinNominalInterestRatePerPeriod,
      final BigDecimal defaultMaxNominalInterestRatePerPeriod,
      final PeriodFrequencyType interestPeriodFrequencyType,
      final BigDecimal defaultAnnualNominalInterestRate, final InterestType interestType,
      final InterestCalculationPeriodType interestCalculationPeriodType,
      final boolean considerPartialPeriodInterest,
      final Integer repayEvery, final PeriodFrequencyType repaymentFrequencyType,
      final Integer defaultNumberOfInstallments,
      final Integer defaultMinNumberOfInstallments, final Integer defaultMaxNumberOfInstallments,
      final Integer graceOnPrincipalPayment, final Integer recurringMoratoriumOnPrincipalPeriods,
      final Integer graceOnInterestPayment, final Integer graceOnInterestCharged,
      final AmortizationType amortizationType,
      final BigDecimal inArrearsTolerance, final List<ChargeProduct> charges,
      final AccountingRuleType accountingRuleType,
      final boolean includeInBorrowerCycle, final LocalDate startDate, final LocalDate closeDate,
      final String externalId,
      final boolean useBorrowerCycle,
      final Set<LoanProductBorrowerCycleVariations> loanProductBorrowerCycleVariations,
      final boolean multiDisburseLoan, final Integer maxTrancheCount,
      final BigDecimal outstandingLoanBalance,
      final Integer graceOnArrearsAgeing, final Integer overdueDaysForNPA,
      final DaysInMonthType daysInMonthType,
      final DaysInYearType daysInYearType, final boolean isInterestRecalculationEnabled,
      final LoanProductInterestRecalculationDetails loanProductInterestRecalculationDetails,
      final Integer minimumDaysBetweenDisbursalAndFirstRepayment, final boolean holdGuarantorFunds,
      final LoanProductGuaranteeDetails loanProductGuaranteeDetails,
      final BigDecimal principalThresholdForLastInstallment,
      final boolean accountMovesOutOfNPAOnlyOnArrearsCompletion, final boolean canDefineEmiAmount,
      final Integer installmentAmountInMultiplesOf,
      final LoanProductConfigurableAttributes loanProductConfigurableAttributes,
      Boolean isLinkedToFloatingInterestRates, FloatingRate floatingRate,
      BigDecimal interestRateDifferential,
      BigDecimal minDifferentialLendingRate, BigDecimal maxDifferentialLendingRate,
      BigDecimal defaultDifferentialLendingRate,
      Boolean isFloatingInterestRateCalculationAllowed, final Boolean isVariableInstallmentsAllowed,
      final Integer minimumGapBetweenInstallments, final Integer maximumGapBetweenInstallments,
      final boolean syncExpectedWithDisbursementDate, final boolean canUseForTopup,
      final boolean isEqualAmortization,
      final List<Rate> rates, final BigDecimal fixedPrincipalPercentagePerInstallment,
      final boolean disallowExpectedDisbursements,
      final boolean allowApprovedDisbursedAmountsOverApplied,
      final String overAppliedCalculationType,
      final Integer overAppliedNumber) {
    this.fund = fund;
    this.transactionProcessingStrategy = transactionProcessingStrategy;
    this.name = name.trim();
    this.shortName = shortName.trim();
    this.productGroup = productGroup;
    if (hasText(description)) {
      this.description = description.trim();
    } else {
      this.description = null;
    }

    if (charges != null) {
      this.charges = charges;
    }

    this.isLinkedToFloatingInterestRate =
        isLinkedToFloatingInterestRates != null && isLinkedToFloatingInterestRates;
    if (isLinkedToFloatingInterestRate) {
      this.floatingRates = new LoanProductFloatingRates(floatingRate, this,
          interestRateDifferential, minDifferentialLendingRate,
          maxDifferentialLendingRate, defaultDifferentialLendingRate,
          isFloatingInterestRateCalculationAllowed);
    }

    this.allowVariableInstallments =
        isVariableInstallmentsAllowed != null && isVariableInstallmentsAllowed;

    if (allowVariableInstallments) {
      this.variableInstallmentConfig = new LoanProductVariableInstallmentConfig(this,
          minimumGapBetweenInstallments,
          maximumGapBetweenInstallments);
    }

    this.loanProductRelatedDetail = new LoanProductRelatedDetail(currency, defaultPrincipal,
        defaultNominalInterestRatePerPeriod,
        interestPeriodFrequencyType, defaultAnnualNominalInterestRate, interestType,
        interestCalculationPeriodType,
        considerPartialPeriodInterest, repayEvery, repaymentFrequencyType,
        defaultNumberOfInstallments, graceOnPrincipalPayment,
        recurringMoratoriumOnPrincipalPeriods, graceOnInterestPayment, graceOnInterestCharged,
        amortizationType,
        inArrearsTolerance, graceOnArrearsAgeing, daysInMonthType, daysInYearType,
        isInterestRecalculationEnabled, isEqualAmortization);

    this.loanProductRelatedDetail.validateRepaymentPeriodWithGraceSettings();

    this.loanProductMinMaxConstraints = new LoanProductMinMaxConstraints(defaultMinPrincipal,
        defaultMaxPrincipal,
        defaultMinNominalInterestRatePerPeriod, defaultMaxNominalInterestRatePerPeriod,
        defaultMinNumberOfInstallments,
        defaultMaxNumberOfInstallments);

    this.accountingRule = accountingRuleType;
    this.includeInBorrowerCycle = includeInBorrowerCycle;
    this.useBorrowerCycle = useBorrowerCycle;

    this.startDate = startDate;
    this.closeDate = closeDate;

    this.externalId = externalId;
    this.borrowerCycleVariations = loanProductBorrowerCycleVariations;
    for (LoanProductBorrowerCycleVariations borrowerCycleVariation : this.borrowerCycleVariations) {
      borrowerCycleVariation.updateLoanProduct(this);
    }
    if (loanProductConfigurableAttributes != null) {
      this.loanConfigurableAttributes = loanProductConfigurableAttributes;
      loanConfigurableAttributes.updateLoanProduct(this);
    }

    this.loanProductTrancheDetails = new LoanProductTrancheDetails(multiDisburseLoan,
        maxTrancheCount, outstandingLoanBalance);
    this.overdueDaysForNPA = overdueDaysForNPA;
    this.loanProductInterestRecalculationDetails = loanProductInterestRecalculationDetails;
    this.minimumDaysBetweenDisbursalAndFirstRepayment = minimumDaysBetweenDisbursalAndFirstRepayment;
    this.holdGuaranteeFunds = holdGuarantorFunds;
    this.loanProductGuaranteeDetails = loanProductGuaranteeDetails;
    this.principalThresholdForLastInstallment = principalThresholdForLastInstallment;
    this.accountMovesOutOfNPAOnlyOnArrearsCompletion = accountMovesOutOfNPAOnlyOnArrearsCompletion;
    this.canDefineInstallmentAmount = canDefineEmiAmount;
    this.installmentAmountInMultiplesOf = installmentAmountInMultiplesOf;
    this.syncExpectedWithDisbursementDate = syncExpectedWithDisbursementDate;
    this.canUseForTopUp = canUseForTopup;
    this.fixedPrincipalPercentagePerInstallment = fixedPrincipalPercentagePerInstallment;

    this.disallowExpectedDisbursements = disallowExpectedDisbursements;
    this.allowApprovedDisbursedAmountsOverApplied = allowApprovedDisbursedAmountsOverApplied;
    this.overAppliedCalculationType = overAppliedCalculationType;
    this.overAppliedNumber = overAppliedNumber;

    if (rates != null) {
      this.rates = rates;
    }
    validateLoanProductPreSave();
  }

  public static LoanProduct assembleFromJson(final Fund fund,
      final ProductGroup productGroup,
      final List<ChargeProduct> productCharges,
      final PostLoanProductsRequest postLoanProductsRequest,
      final AprCalculator aprCalculator, FloatingRate floatingRate,
      final List<Rate> productRates) {

    final String name = postLoanProductsRequest.getName();
    final String shortName = postLoanProductsRequest.getShortName();
    final String description = postLoanProductsRequest.getDescription();
    final String currencyCode = postLoanProductsRequest.getCurrencyCode();
    final Integer digitsAfterDecimal = postLoanProductsRequest.getDigitsAfterDecimal();
    final Integer inMultiplesOf = postLoanProductsRequest.getInMultiplesOf();

    final TransactionProcessingStrategy loanTransactionProcessingStrategy = postLoanProductsRequest.getTransactionProcessingStrategy();

    final MonetaryCurrency currency = new MonetaryCurrency(currencyCode, digitsAfterDecimal,
        inMultiplesOf);
    final BigDecimal principal = postLoanProductsRequest.getPrincipal();
    final BigDecimal minPrincipal = postLoanProductsRequest.getMinPrincipal();
    final BigDecimal maxPrincipal = postLoanProductsRequest.getMaxPrincipal();

    final InterestType interestType = postLoanProductsRequest.getInterestType();
    final InterestCalculationPeriodType interestCalculationPeriodType = postLoanProductsRequest.getInterestCalculationPeriodType();
    final boolean allowPartialPeriodInterestCalculation = postLoanProductsRequest.isAllowPartialPeriodInterestCalculation();
    final AmortizationType amortizationType = postLoanProductsRequest.getAmortizationType();
    final PeriodFrequencyType repaymentFrequencyType = postLoanProductsRequest.getRepaymentFrequencyType();
    PeriodFrequencyType interestFrequencyType = PeriodFrequencyType.INVALID;
    BigDecimal interestRatePerPeriod = null;
    BigDecimal minInterestRatePerPeriod = null;
    BigDecimal maxInterestRatePerPeriod = null;
    BigDecimal annualInterestRate = null;
    BigDecimal interestRateDifferential = null;
    BigDecimal minDifferentialLendingRate = null;
    BigDecimal maxDifferentialLendingRate = null;
    BigDecimal defaultDifferentialLendingRate = null;
    Boolean isFloatingInterestRateCalculationAllowed = null;

    Integer minimumGapBetweenInstallments = null;
    Integer maximumGapBetweenInstallments = null;

    final Integer repaymentEvery = postLoanProductsRequest.getRepaymentEvery();
    final Integer numberOfRepayments = postLoanProductsRequest.getNumberOfRepayments();
    final Boolean isLinkedToFloatingInterestRates = postLoanProductsRequest.getIsLinkedToFloatingInterestRates();
    if (isLinkedToFloatingInterestRates != null && isLinkedToFloatingInterestRates) {
      interestRateDifferential = postLoanProductsRequest.getInterestRateDifferential();
      minDifferentialLendingRate = postLoanProductsRequest.getMinDifferentialLendingRate();
      maxDifferentialLendingRate = postLoanProductsRequest.getMaxDifferentialLendingRate();
      defaultDifferentialLendingRate = postLoanProductsRequest.getDefaultDifferentialLendingRate();
      isFloatingInterestRateCalculationAllowed = postLoanProductsRequest.getIsFloatingInterestRateCalculationAllowed();
    } else {
      interestFrequencyType = postLoanProductsRequest.getInterestRateFrequencyType();
      interestRatePerPeriod = postLoanProductsRequest.getInterestRatePerPeriod();
      minInterestRatePerPeriod = postLoanProductsRequest.getMinInterestRatePerPeriod();
      maxInterestRatePerPeriod = postLoanProductsRequest.getMaxInterestRatePerPeriod();
      annualInterestRate = aprCalculator.calculateFrom(interestFrequencyType, interestRatePerPeriod,
          numberOfRepayments, repaymentEvery, repaymentFrequencyType);
    }

    final Boolean isVariableInstallmentsAllowed = postLoanProductsRequest.getAllowVariableInstallments();
    if (isVariableInstallmentsAllowed != null && isVariableInstallmentsAllowed) {
      minimumGapBetweenInstallments = postLoanProductsRequest.getMinimumGap();
      maximumGapBetweenInstallments = postLoanProductsRequest.getMaximumGap();
    }

    final Integer minNumberOfRepayments = postLoanProductsRequest.getMinNumberOfRepayments();
    final Integer maxNumberOfRepayments = postLoanProductsRequest.getMaxNumberOfRepayments();
    final BigDecimal inArrearsTolerance = postLoanProductsRequest.getInArrearsTolerance();

    // grace details
    final Integer graceOnPrincipalPayment = postLoanProductsRequest.getGraceOnPrincipalPayment();
    final Integer recurringMoratoriumOnPrincipalPeriods = postLoanProductsRequest.getGraceOnPrincipalPayment();
    final Integer graceOnInterestPayment = postLoanProductsRequest.getGraceOnInterestPayment();
    final Integer graceOnInterestCharged = postLoanProductsRequest.getGraceOnInterestCharged();
    final Integer minimumDaysBetweenDisbursalAndFirstRepayment = postLoanProductsRequest.getMinimumDaysBetweenDisbursalAndFirstRepayment();

    final AccountingRuleType accountingRuleType = postLoanProductsRequest.getAccountingRule();
    final boolean includeInBorrowerCycle = postLoanProductsRequest.isIncludeInBorrowerCycle();

    final LocalDate startDate = postLoanProductsRequest.getStartDate();
    final LocalDate closeDate = postLoanProductsRequest.getCloseDate();
    final String externalId = postLoanProductsRequest.getExternalId();

    final boolean useBorrowerCycle = postLoanProductsRequest.isUseBorrowerCycle();
    final Set<LoanProductBorrowerCycleVariations> loanProductBorrowerCycleVariations = new HashSet<>();

    if (useBorrowerCycle) {
      postLoanProductsRequest.getPrincipalVariationsForBorrowerCycle().forEach(
          borrowerCycleVariation -> loanProductBorrowerCycleVariations.add(
              new LoanProductBorrowerCycleVariations(
                  borrowerCycleVariation.getBorrowerCycleNumber(),
                  LoanProductParamType.PRINCIPAL,
                  borrowerCycleVariation.getValueConditionType(),
                  borrowerCycleVariation.getMinValue(),
                  borrowerCycleVariation.getMaxValue(),
                  borrowerCycleVariation.getDefaultValue())));
      postLoanProductsRequest.getInterestRateVariationsForBorrowerCycle().forEach(
          borrowerCycleVariation -> loanProductBorrowerCycleVariations.add(
              new LoanProductBorrowerCycleVariations(
                  borrowerCycleVariation.getBorrowerCycleNumber(),
                  LoanProductParamType.INTEREST_RATE,
                  borrowerCycleVariation.getValueConditionType(),
                  borrowerCycleVariation.getMinValue(),
                  borrowerCycleVariation.getMaxValue(),
                  borrowerCycleVariation.getDefaultValue())));
      postLoanProductsRequest.getNumberOfRepaymentVariationsForBorrowerCycle().forEach(
          borrowerCycleVariation -> loanProductBorrowerCycleVariations.add(
              new LoanProductBorrowerCycleVariations(
                  borrowerCycleVariation.getBorrowerCycleNumber(),
                  LoanProductParamType.REPAYMENT,
                  borrowerCycleVariation.getValueConditionType(),
                  borrowerCycleVariation.getMinValue(),
                  borrowerCycleVariation.getMaxValue(),
                  borrowerCycleVariation.getDefaultValue())));
    }

    final boolean multiDisburseLoan = postLoanProductsRequest.isMultiDisburseLoan();
    Integer maxTrancheCount = null;
    BigDecimal outstandingLoanBalance = null;
    if (multiDisburseLoan) {
      outstandingLoanBalance = postLoanProductsRequest.getOutstandingLoanBalance();
      maxTrancheCount = postLoanProductsRequest.getMaxTrancheCount();
    }

    final Integer graceOnArrearsAgeing = postLoanProductsRequest.getGraceOnArrearsAgeing();

    final Integer overdueDaysForNPA = postLoanProductsRequest.getOverdueDaysForNPA();

    // Interest recalculation settings
    final boolean isInterestRecalculationEnabled = postLoanProductsRequest.getIsInterestRecalculationEnabled();
    final DaysInMonthType daysInMonthType = postLoanProductsRequest.getDaysInMonthType();

    final DaysInYearType daysInYearType = postLoanProductsRequest.getDaysInYearType();

    LoanProductInterestRecalculationDetails interestRecalculationSettings = null;

    if (isInterestRecalculationEnabled) {
      interestRecalculationSettings = LoanProductInterestRecalculationDetails.createFrom(
          postLoanProductsRequest);
    }

    final boolean holdGuarantorFunds = postLoanProductsRequest.isHoldGuaranteeFunds();
    LoanProductGuaranteeDetails loanProductGuaranteeDetails = null;
    if (holdGuarantorFunds) {
      loanProductGuaranteeDetails = LoanProductGuaranteeDetails.createFrom(postLoanProductsRequest);
    }

    LoanProductConfigurableAttributes loanConfigurableAttributes;
    if (postLoanProductsRequest.getAllowAttributeOverrides() != null) {
      loanConfigurableAttributes = LoanProductConfigurableAttributes.createFrom(
          postLoanProductsRequest);
    } else {
      loanConfigurableAttributes = LoanProductConfigurableAttributes.populateDefaultsForConfigurableAttributes();
    }

    BigDecimal principalThresholdForLastInstallment = postLoanProductsRequest.getPrincipalThresholdForLastInstallment();

    if (principalThresholdForLastInstallment == null) {
      principalThresholdForLastInstallment = multiDisburseLoan
          ? LoanProductConstants.DEFAULT_PRINCIPAL_THRESHOLD_FOR_MULTI_DISBURSE_LOAN
          : LoanProductConstants.DEFAULT_PRINCIPAL_THRESHOLD_FOR_SINGLE_DISBURSE_LOAN;
    }
    final boolean accountMovesOutOfNPAOnlyOnArrearsCompletion = postLoanProductsRequest.isAccountMovesOutOfNPAOnlyOnArrearsCompletion();
    final boolean canDefineEmiAmount = postLoanProductsRequest.isCanDefineInstallmentAmount();
    final Integer installmentAmountInMultiplesOf = postLoanProductsRequest.getInstallmentAmountInMultiplesOf();

    final boolean syncExpectedWithDisbursementDate = postLoanProductsRequest.isSyncExpectedWithDisbursementDate();

    final boolean canUseForTopUp = postLoanProductsRequest.isCanUseForTopUp();

    final boolean isEqualAmortization = postLoanProductsRequest.isEqualAmortization();

    BigDecimal fixedPrincipalPercentagePerInstallment = postLoanProductsRequest.getFixedPrincipalPercentagePerInstallment();

    final boolean disallowExpectedDisbursements = postLoanProductsRequest.isDisallowExpectedDisbursements();

    final boolean allowApprovedDisbursedAmountsOverApplied = postLoanProductsRequest.isAllowApprovedDisbursedAmountsOverApplied();

    final String overAppliedCalculationType = postLoanProductsRequest.getOverAppliedCalculationType();

    final Integer overAppliedNumber = postLoanProductsRequest.getOverAppliedNumber();

    return new LoanProduct(fund, loanTransactionProcessingStrategy, name, shortName,
        productGroup, description,
        currency, principal, minPrincipal,
        maxPrincipal, interestRatePerPeriod, minInterestRatePerPeriod, maxInterestRatePerPeriod,
        interestFrequencyType,
        annualInterestRate, interestType, interestCalculationPeriodType,
        allowPartialPeriodInterestCalculation, repaymentEvery,
        repaymentFrequencyType, numberOfRepayments, minNumberOfRepayments, maxNumberOfRepayments,
        graceOnPrincipalPayment,
        recurringMoratoriumOnPrincipalPeriods, graceOnInterestPayment, graceOnInterestCharged,
        amortizationType,
        inArrearsTolerance, productCharges, accountingRuleType, includeInBorrowerCycle, startDate,
        closeDate, externalId,
        useBorrowerCycle, loanProductBorrowerCycleVariations, multiDisburseLoan, maxTrancheCount,
        outstandingLoanBalance,
        graceOnArrearsAgeing, overdueDaysForNPA, daysInMonthType, daysInYearType,
        isInterestRecalculationEnabled,
        interestRecalculationSettings, minimumDaysBetweenDisbursalAndFirstRepayment,
        holdGuarantorFunds,
        loanProductGuaranteeDetails, principalThresholdForLastInstallment,
        accountMovesOutOfNPAOnlyOnArrearsCompletion,
        canDefineEmiAmount, installmentAmountInMultiplesOf, loanConfigurableAttributes,
        isLinkedToFloatingInterestRates,
        floatingRate, interestRateDifferential, minDifferentialLendingRate,
        maxDifferentialLendingRate,
        defaultDifferentialLendingRate, isFloatingInterestRateCalculationAllowed,
        isVariableInstallmentsAllowed,
        minimumGapBetweenInstallments, maximumGapBetweenInstallments,
        syncExpectedWithDisbursementDate, canUseForTopUp,
        isEqualAmortization, productRates, fixedPrincipalPercentagePerInstallment,
        disallowExpectedDisbursements,
        allowApprovedDisbursedAmountsOverApplied, overAppliedCalculationType, overAppliedNumber);

  }

  public void update(PutLoanProductsRequest putLoanProductsRequest) {

  }

  public void updateLoanProductInRelatedClasses() {
    if (this.isInterestRecalculationEnabled()) {
      this.loanProductInterestRecalculationDetails.updateProduct(this);
    }
    if (this.holdGuaranteeFunds) {
      this.loanProductGuaranteeDetails.updateProduct(this);
    }
  }

  private List<Long> fetchAllVariationIds() {
    List<Long> list = new ArrayList<>();
    for (LoanProductBorrowerCycleVariations cycleVariation : this.borrowerCycleVariations) {
      list.add(cycleVariation.getId());
    }
    return list;
  }

  private void clearVariations(LoanProductParamType paramType, boolean clearAll) {
    if (clearAll) {
      this.borrowerCycleVariations.clear();
    } else {
      Set<LoanProductBorrowerCycleVariations> remove = new HashSet<>();
      for (LoanProductBorrowerCycleVariations borrowerCycleVariation : this.borrowerCycleVariations) {
        if (paramType.equals(borrowerCycleVariation.getParamType())) {
          remove.add(borrowerCycleVariation);
        }
      }
      this.borrowerCycleVariations.removeAll(remove);
    }
  }

  public void validateLoanProductPreSave() {

    if (this.disallowExpectedDisbursements) {
      if (!this.isMultiDisburseLoan()) {
        throw new LoanProductGeneralRuleException(
            "allowMultipleDisbursal.not.set.disallowExpectedDisbursements.cant.be.set",
            "Allow Multiple Disbursal Not Set - Disallow Expected Disbursal Can't Be Set");
      }
    }

    if (this.allowApprovedDisbursedAmountsOverApplied) {
      if (!this.disallowExpectedDisbursements) {
        throw new LoanProductGeneralRuleException(
            "disallowExpectedDisbursements.not.set.allowApprovedDisbursedAmountsOverApplied.cant.be.set",
            "Disallow Expected Disbursal Not Set - Allow Approved / Disbursed Amounts Over Applied Can't Be Set");
      }
    }

    if (this.overAppliedCalculationType == null || this.overAppliedCalculationType.isEmpty()) {
      if (this.allowApprovedDisbursedAmountsOverApplied) {
        throw new LoanProductGeneralRuleException(
            "allowApprovedDisbursedAmountsOverApplied.is.set.overAppliedCalculationType.is.mandatory",
            "Allow Approved / Disbursed Amounts Over Applied is Set - Over Applied Calculation Type is Mandatory");
      }

    } else {
      if (!this.allowApprovedDisbursedAmountsOverApplied) {
        throw new LoanProductGeneralRuleException(
            "allowApprovedDisbursedAmountsOverApplied.is.not.set.overAppliedCalculationType.cant.be.entered",
            "Allow Approved / Disbursed Amounts Over Applied is Not Set - Over Applied Calculation Type Can't Be Entered");
      }

      List<String> overAppliedCalculationTypeAllowedValues = Arrays.asList("percentage", "flat");
      if (!overAppliedCalculationTypeAllowedValues.contains(this.overAppliedCalculationType)) {
        throw new LoanProductGeneralRuleException(
            "overAppliedCalculationType.must.be.percentage.or.flat",
            "Over Applied Calculation Type Must Be 'percentage' or 'flat'");
      }
    }

    if (this.overAppliedNumber != null) {
      if (!this.allowApprovedDisbursedAmountsOverApplied) {
        throw new LoanProductGeneralRuleException(
            "allowApprovedDisbursedAmountsOverApplied.is.not.set.overAppliedNumber.cant.be.entered",
            "Allow Approved / Disbursed Amounts Over Applied is Not Set - Over Applied Number Can't Be Entered");
      }
    } else {
      if (this.allowApprovedDisbursedAmountsOverApplied) {
        throw new LoanProductGeneralRuleException(
            "allowApprovedDisbursedAmountsOverApplied.is.set.overAppliedNumber.is.mandatory",
            "Allow Approved / Disbursed Amounts Over Applied is Set - Over Applied Number is Mandatory");
      }
    }

  }

  public MonetaryCurrency getCurrency() {
    return this.loanProductRelatedDetail.getCurrency();
  }

  public void update(final Fund fund) {
    this.fund = fund;
  }

  public void update(final TransactionProcessingStrategy strategy) {
    this.transactionProcessingStrategy = strategy;
  }

  public TransactionProcessingStrategy getRepaymentStrategy() {
    return this.transactionProcessingStrategy;
  }

  public boolean hasCurrencyCodeOf(final String currencyCode) {
    return this.loanProductRelatedDetail.hasCurrencyCodeOf(currencyCode);
  }

  public boolean update(final List<ChargeProduct> newProductCharges) {
    if (newProductCharges == null) {
      return false;
    }

    boolean updated = false;
    if (this.charges != null) {
      final Set<ChargeProduct> currentSetOfCharges = new HashSet<>(this.charges);
      final Set<ChargeProduct> newSetOfCharges = new HashSet<>(newProductCharges);

      if (!currentSetOfCharges.equals(newSetOfCharges)) {
        updated = true;
        this.charges = newProductCharges;
      }
    } else {
      updated = true;
      this.charges = newProductCharges;
    }
    return updated;
  }

  public boolean updateRates(final List<Rate> newProductRates) {
    if (newProductRates == null) {
      return false;
    }

    boolean updated = false;
    if (this.rates != null) {
      final Set<Rate> currentSetOfCharges = new HashSet<>(this.rates);
      final Set<Rate> newSetOfCharges = new HashSet<>(newProductRates);

      if (!currentSetOfCharges.equals(newSetOfCharges)) {
        updated = true;
        this.rates = newProductRates;
      }
    } else {
      updated = true;
      this.rates = newProductRates;
    }
    return updated;
  }

  public void update(final LoanProductConfigurableAttributes loanConfigurableAttributes) {
    this.loanConfigurableAttributes = loanConfigurableAttributes;
  }

  public LoanProductConfigurableAttributes getLoanProductConfigurableAttributes() {
    return this.loanConfigurableAttributes;
  }

  private LoanProductFloatingRates loanProductFloatingRates() {
    this.floatingRates =
        this.floatingRates == null ? new LoanProductFloatingRates(null, this, null, null, null,
            null, false)
            : this.floatingRates;
    return this.floatingRates;
  }

  public LoanProductVariableInstallmentConfig loanProductVariableInstallmentConfig() {
    this.variableInstallmentConfig =
        this.variableInstallmentConfig == null ? new LoanProductVariableInstallmentConfig(this,
            null, null)
            : this.variableInstallmentConfig;
    return this.variableInstallmentConfig;
  }

  public boolean isAccountingDisabled() {
    return AccountingRuleType.NONE.equals(this.accountingRule);
  }

  public boolean isCashBasedAccountingEnabled() {
    return AccountingRuleType.CASH_BASED.equals(this.accountingRule);
  }

  public boolean isAccrualBasedAccountingEnabled() {
    return isUpfrontAccrualAccountingEnabled() || isPeriodicAccrualAccountingEnabled();
  }

  public boolean isUpfrontAccrualAccountingEnabled() {
    return AccountingRuleType.ACCRUAL_UPFRONT.equals(this.accountingRule);
  }

  public boolean isPeriodicAccrualAccountingEnabled() {
    return AccountingRuleType.ACCRUAL_PERIODIC.equals(this.accountingRule);
  }

  public BigDecimal getPrincipal() {
    return this.loanProductRelatedDetail.getPrincipal();
  }

  public Money getPrincipalAmount() {
    return this.loanProductRelatedDetail.getPrincipalMoney();
  }

  public Money getMinPrincipalAmount() {
    return Money.of(this.loanProductRelatedDetail.getCurrency(),
        loanProductMinMaxConstraints().getMinPrincipal());
  }

  public BigDecimal getMinPrincipal() {
    return loanProductMinMaxConstraints().getMinPrincipal();
  }

  public BigDecimal getMaxPrincipal() {
    return loanProductMinMaxConstraints().getMaxPrincipal();
  }

  public Money getMaxPrincipalAmount() {
    return Money.of(this.loanProductRelatedDetail.getCurrency(),
        loanProductMinMaxConstraints().getMaxPrincipal());
  }

  public BigDecimal getNominalInterestRatePerPeriod() {
    return this.loanProductRelatedDetail.getNominalInterestRatePerPeriod();
  }

  public PeriodFrequencyType getInterestPeriodFrequencyType() {
    return this.loanProductRelatedDetail.getInterestPeriodFrequencyType();
  }

  public BigDecimal getMinNominalInterestRatePerPeriod() {
    return loanProductMinMaxConstraints().getMinNominalInterestRatePerPeriod();
  }

  public BigDecimal getMaxNominalInterestRatePerPeriod() {
    return loanProductMinMaxConstraints().getMaxNominalInterestRatePerPeriod();
  }

  public Integer getNumberOfRepayments() {
    return this.loanProductRelatedDetail.getNumberOfRepayments();
  }

  public Integer getMinNumberOfRepayments() {
    return loanProductMinMaxConstraints().getMinNumberOfRepayments();
  }

  public Integer getMaxNumberOfRepayments() {
    return loanProductMinMaxConstraints().getMaxNumberOfRepayments();
  }

  public LoanProductMinMaxConstraints loanProductMinMaxConstraints() {
    // If all min and max fields are null then loanProductMinMaxConstraints
    // initialising to null
    // Reset LoanProductMinMaxConstraints with null values.
    this.loanProductMinMaxConstraints = this.loanProductMinMaxConstraints == null
        ? new LoanProductMinMaxConstraints(null, null, null, null, null, null)
        : this.loanProductMinMaxConstraints;
    return this.loanProductMinMaxConstraints;
  }

  public String productName() {
    return this.name;
  }

  public boolean useBorrowerCycle() {
    return this.useBorrowerCycle;
  }

  public boolean isMultiDisburseLoan() {
    return this.loanProductTrancheDetails.isMultiDisburseLoan();
  }

  public BigDecimal outstandingLoanBalance() {
    return this.loanProductTrancheDetails.getOutstandingLoanBalance();
  }

  public Integer maxTrancheCount() {
    return this.loanProductTrancheDetails.getMaxTrancheCount();
  }

  public boolean isInterestRecalculationEnabled() {
    return this.loanProductRelatedDetail.isInterestRecalculationEnabled();
  }

  public Integer getMinimumDaysBetweenDisbursalAndFirstRepayment() {
    return this.minimumDaysBetweenDisbursalAndFirstRepayment == null ? 0
        : this.minimumDaysBetweenDisbursalAndFirstRepayment;
  }

  public LoanProductBorrowerCycleVariations fetchLoanProductBorrowerCycleVariationById(Long id) {
    LoanProductBorrowerCycleVariations borrowerCycleVariation = null;
    for (LoanProductBorrowerCycleVariations cycleVariation : this.borrowerCycleVariations) {
      if (id.equals(cycleVariation.getId())) {
        borrowerCycleVariation = cycleVariation;
        break;
      }
    }
    return borrowerCycleVariation;
  }

  public boolean syncExpectedWithDisbursementDate() {
    return syncExpectedWithDisbursementDate;
  }


  public Map<String, BigDecimal> fetchBorrowerCycleVariationsForCycleNumber(
      final Integer cycleNumber) {
    Map<String, BigDecimal> borrowerCycleVariations = new HashMap<>();
    borrowerCycleVariations.put(LoanProductConstants.PRINCIPAL,
        this.loanProductRelatedDetail.getPrincipalMoney().getAmount());
    borrowerCycleVariations.put(LoanProductConstants.INTEREST_RATE_PER_PERIOD,
        this.loanProductRelatedDetail.getNominalInterestRatePerPeriod());
    if (this.loanProductRelatedDetail.getNumberOfRepayments() != null) {
      borrowerCycleVariations.put(LoanProductConstants.MAX_INTEREST_RATE_PER_PERIOD,
          BigDecimal.valueOf(this.loanProductRelatedDetail.getNumberOfRepayments()));
    }

    if (this.loanProductMinMaxConstraints != null) {
      borrowerCycleVariations.put(LoanProductConstants.MIN_PRINCIPAL,
          this.loanProductMinMaxConstraints.getMinPrincipal());
      borrowerCycleVariations.put(LoanProductConstants.MAX_PRINCIPAL,
          this.loanProductMinMaxConstraints.getMaxPrincipal());
      borrowerCycleVariations.put(LoanProductConstants.MIN_INTEREST_RATE_PER_PERIOD,
          this.loanProductMinMaxConstraints.getMinNominalInterestRatePerPeriod());
      borrowerCycleVariations.put(LoanProductConstants.MAX_INTEREST_RATE_PER_PERIOD,
          this.loanProductMinMaxConstraints.getMaxNominalInterestRatePerPeriod());

      if (this.loanProductMinMaxConstraints.getMinNumberOfRepayments() != null) {
        borrowerCycleVariations.put(LoanProductConstants.MIN_NUMBER_OF_REPAYMENTS,
            BigDecimal.valueOf(this.loanProductMinMaxConstraints.getMinNumberOfRepayments()));
      }

      if (this.loanProductMinMaxConstraints.getMaxNumberOfRepayments() != null) {
        borrowerCycleVariations.put(LoanProductConstants.MAX_NUMBER_OF_REPAYMENTS,
            BigDecimal.valueOf(this.loanProductMinMaxConstraints.getMaxNumberOfRepayments()));
      }
    }
    if (cycleNumber > 0) {
      Integer principalCycleUsed = 0;
      Integer interestCycleUsed = 0;
      Integer repaymentCycleUsed = 0;
      for (LoanProductBorrowerCycleVariations cycleVariation : this.borrowerCycleVariations) {
        if (cycleVariation.getBorrowerCycleNumber().equals(cycleNumber)
            && cycleVariation.getValueConditionType().equals(LoanProductValueConditionType.EQUAL)) {
          switch (cycleVariation.getParamType()) {
            case PRINCIPAL:
              borrowerCycleVariations.put(LoanProductConstants.PRINCIPAL,
                  cycleVariation.getDefaultValue());
              borrowerCycleVariations.put(LoanProductConstants.MIN_PRINCIPAL,
                  cycleVariation.getMinValue());
              borrowerCycleVariations.put(LoanProductConstants.MAX_PRINCIPAL,
                  cycleVariation.getMaxValue());
              principalCycleUsed = cycleVariation.getBorrowerCycleNumber();
              break;
            case INTEREST_RATE:
              borrowerCycleVariations.put(LoanProductConstants.INTEREST_RATE_PER_PERIOD,
                  cycleVariation.getDefaultValue());
              borrowerCycleVariations.put(LoanProductConstants.MIN_INTEREST_RATE_PER_PERIOD,
                  cycleVariation.getMinValue());
              borrowerCycleVariations.put(LoanProductConstants.MAX_INTEREST_RATE_PER_PERIOD,
                  cycleVariation.getMaxValue());
              interestCycleUsed = cycleVariation.getBorrowerCycleNumber();
              break;
            case REPAYMENT:
              borrowerCycleVariations.put(LoanProductConstants.MAX_INTEREST_RATE_PER_PERIOD,
                  cycleVariation.getDefaultValue());
              borrowerCycleVariations.put(LoanProductConstants.MIN_NUMBER_OF_REPAYMENTS,
                  cycleVariation.getMinValue());
              borrowerCycleVariations.put(LoanProductConstants.MAX_NUMBER_OF_REPAYMENTS,
                  cycleVariation.getMaxValue());
              repaymentCycleUsed = cycleVariation.getBorrowerCycleNumber();
              break;
            default:
              break;
          }
        } else if (cycleVariation.getBorrowerCycleNumber() < cycleNumber
            && cycleVariation.getValueConditionType()
            .equals(LoanProductValueConditionType.GREATER_THAN)) {
          switch (cycleVariation.getParamType()) {
            case PRINCIPAL:
              if (principalCycleUsed < cycleVariation.getBorrowerCycleNumber()) {
                borrowerCycleVariations.put(LoanProductConstants.PRINCIPAL,
                    cycleVariation.getDefaultValue());
                borrowerCycleVariations.put(LoanProductConstants.MIN_PRINCIPAL,
                    cycleVariation.getMinValue());
                borrowerCycleVariations.put(LoanProductConstants.MAX_PRINCIPAL,
                    cycleVariation.getMaxValue());
                principalCycleUsed = cycleVariation.getBorrowerCycleNumber();
              }
              break;
            case INTEREST_RATE:
              if (interestCycleUsed < cycleVariation.getBorrowerCycleNumber()) {
                borrowerCycleVariations.put(LoanProductConstants.INTEREST_RATE_PER_PERIOD,
                    cycleVariation.getDefaultValue());
                borrowerCycleVariations.put(LoanProductConstants.MIN_INTEREST_RATE_PER_PERIOD,
                    cycleVariation.getMinValue());
                borrowerCycleVariations.put(LoanProductConstants.MAX_INTEREST_RATE_PER_PERIOD,
                    cycleVariation.getMaxValue());
                interestCycleUsed = cycleVariation.getBorrowerCycleNumber();
              }
              break;
            case REPAYMENT:
              if (repaymentCycleUsed < cycleVariation.getBorrowerCycleNumber()) {
                borrowerCycleVariations.put(LoanProductConstants.MAX_INTEREST_RATE_PER_PERIOD,
                    cycleVariation.getDefaultValue());
                borrowerCycleVariations.put(LoanProductConstants.MIN_NUMBER_OF_REPAYMENTS,
                    cycleVariation.getMinValue());
                borrowerCycleVariations.put(LoanProductConstants.MAX_NUMBER_OF_REPAYMENTS,
                    cycleVariation.getMaxValue());
                repaymentCycleUsed = cycleVariation.getBorrowerCycleNumber();
              }
              break;
            default:
              break;
          }
        }
      }
    }
    return borrowerCycleVariations;
  }

  public DaysInMonthType fetchDaysInMonthType() {
    return this.loanProductRelatedDetail.fetchDaysInMonthType();
  }

  public DaysInYearType fetchDaysInYearType() {
    return this.loanProductRelatedDetail.fetchDaysInYearType();
  }


  public boolean isHoldGuaranteeFundsEnabled() {
    return this.holdGuaranteeFunds;
  }


  public boolean isArrearsBasedOnOriginalSchedule() {
    boolean isBasedOnOriginalSchedule = false;
    if (getLoanProductInterestRecalculationDetails() != null) {
      isBasedOnOriginalSchedule = getLoanProductInterestRecalculationDetails().isArrearsBasedOnOriginalSchedule();
    }
    return isBasedOnOriginalSchedule;
  }

  public boolean canDefineInstallmentAmount() {
    return this.canDefineInstallmentAmount;
  }


  public LoanPreClosureInterestCalculationStrategy preCloseInterestCalculationStrategy() {
    LoanPreClosureInterestCalculationStrategy preCloseInterestCalculationStrategy = LoanPreClosureInterestCalculationStrategy.NONE;
    if (this.isInterestRecalculationEnabled()) {
      preCloseInterestCalculationStrategy = getLoanProductInterestRecalculationDetails().getPreClosureInterestCalculationStrategy();
    }
    return preCloseInterestCalculationStrategy;
  }

  public String fetchStatus() {
    String status;
    if (closeDate != null && closeDate.isBefore(LocalDate.now())) {
      status = "loanProduct.inActive";
    } else {
      status = "loanProduct.active";
    }
    return status;
  }


  public Collection<FloatingRatePeriodData> fetchInterestRates(
      final FloatingRateDTO floatingRateDTO) {
    Collection<FloatingRatePeriodData> applicableRates = new ArrayList<>(1);
    if (isLinkedToFloatingInterestRate) {
      applicableRates = getFloatingRates().fetchInterestRates(floatingRateDTO);
    }
    return applicableRates;
  }

  public boolean isEqualAmortization() {
    return loanProductRelatedDetail.isEqualAmortization();
  }

}
