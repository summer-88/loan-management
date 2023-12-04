package com.lipalater.loan.infrastracture.loan.entity;

import com.lipalater.loan.domain.loan.enums.AccountingRule;
import com.lipalater.loan.domain.loan.enums.AmortizationType;
import com.lipalater.loan.domain.loan.enums.DaysInMonthType;
import com.lipalater.loan.domain.loan.enums.DaysInYearType;
import com.lipalater.loan.domain.loan.enums.FrequencyType;
import com.lipalater.loan.domain.loan.enums.InterestCalculationPeriodType;
import com.lipalater.loan.domain.loan.enums.InterestRecalculationCompoundingMethod;
import com.lipalater.loan.domain.loan.enums.InterestType;
import com.lipalater.loan.domain.loan.enums.PreClosureInterestCalculationStrategy;
import com.lipalater.loan.domain.loan.enums.ProductStatus;
import com.lipalater.loan.domain.loan.enums.RecalculationRestFrequencyType;
import com.lipalater.loan.domain.loan.enums.RescheduleStrategyMethod;
import com.lipalater.loan.domain.loan.enums.TransactionProcessingStrategyId;
import com.lipalater.loan.infrastracture.common.entity.AuditableEntity;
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
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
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
@Entity
@Table(name = "loan_product", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"name"}, name = "unq_name"),
    @UniqueConstraint(columnNames = {"short_name"}, name = "unq_short_name")})
public class LoanProductEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = 2129449937549643942L;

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

  @ManyToOne
  @JoinColumn(name = "fund_id")
  private FundEntity fund;

  @Embedded
  private LoanProductRelatedDetail loanProductRelatedDetail;

  @Embedded
  private LoanProductMinMaxConstraints loanProductMinMaxConstraints;

  @Embedded
  private LoanProductTrancheDetails loanProductTrancheDetails;

  @Column(name = "loan_transaction_strategy_code", nullable = false)
  private String transactionProcessingStrategyCode;

  @Column(name = "accounting_rule", length = 32)
  @Enumerated(EnumType.STRING)
  private AccountingRule accountingRule;

  @Column(name = "include_in_borrower_cycle")
  private Boolean includeInBorrowerCycle;

  @Column(name = "use_borrower_cycle")
  private Boolean useBorrowerCycle;

  @Column(name = "start_date")
  private LocalDate startDate;

  @Column(name = "close_date")
  private LocalDate closeDate;

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "loanProduct", orphanRemoval = true, fetch = FetchType.EAGER)
  private Set<LoanProductBorrowerCycleVariationsEntity> borrowerCycleVariations = new HashSet<>();







  @Column(name = "status", length = 32)
  @Enumerated(EnumType.STRING)
  private ProductStatus status;

  @Column(name = "product_group_id")
  private Integer productGroupId;

  @Size(max = 8)
  @NotBlank
  @Column(name = "currency_code", nullable = false, length = 8)
  private String currencyCode;

  @Column(name = "principal", precision = 16, scale = 6)
  private BigDecimal principal;

  @Column(name = "min_principal", precision = 16, scale = 6)
  private BigDecimal minPrincipal;

  @Column(name = "max_principal", precision = 16, scale = 6)
  private BigDecimal maxPrincipal;

  @NotNull
  @Column(name = "number_of_repayments", nullable = false)
  private Integer numberOfRepayments;

  @Column(name = "min_number_of_repayments")
  private Integer minNumberOfRepayments;

  @Column(name = "max_number_of_repayments")
  private Integer maxNumberOfRepayments;

  @NotNull
  @Column(name = "repayment_every", nullable = false)
  private Integer repaymentEvery;

  @NotNull
  @Column(name = "repayment_frequency_type", nullable = false, length = 64)
  @Enumerated(EnumType.STRING)
  private FrequencyType repaymentFrequencyType;

  @Column(name = "interest_rate_per_period", precision = 10, scale = 6)
  private BigDecimal interestRatePerPeriod;

  @Column(name = "min_interest_rate_per_period", precision = 10, scale = 6)
  private BigDecimal minInterestRatePerPeriod;

  @Column(name = "max_interest_rate_per_period", precision = 10, scale = 6)
  private BigDecimal maxInterestRatePerPeriod;

  @Column(name = "interest_rate_frequency_type", length = 16)
  @Enumerated(EnumType.STRING)
  private FrequencyType interestRateFrequencyType;

  @Column(name = "annual_interest_rate", precision = 10, scale = 6)
  private BigDecimal annualInterestRate;

  @Column(name = "is_linked_to_floating_interest_rates")
  private Boolean isLinkedToFloatingInterestRates;

  @Column(name = "is_floating_interest_rate_calculation_allowed")
  private Boolean isFloatingInterestRateCalculationAllowed;

  @Column(name = "allow_variable_installments")
  private Boolean allowVariableInstallments;

  @Column(name = "minimum_gap")
  private Integer minimumGap;

  @Column(name = "maximum_gap")
  private Integer maximumGap;

  @NotNull
  @Column(name = "amortization_type", nullable = false, length = 32)
  @Enumerated(EnumType.STRING)
  private AmortizationType amortizationType;

  @NotNull
  @Column(name = "interest_type", nullable = false, length = 32)
  @Enumerated(EnumType.STRING)
  private InterestType interestType;

  @NotNull
  @Column(name = "interest_calculation_period_type", nullable = false, length = 64)
  @Enumerated(EnumType.STRING)
  private InterestCalculationPeriodType interestCalculationPeriodType;

  @Column(name = "allow_partial_period_interest_calculation")
  private Boolean allowPartialPeriodInterestCalculation;

  @Column(name = "in_arrears_tolerance")
  private Integer inArrearsTolerance;

  @NotNull
  @Column(name = "transaction_processing_strategy_id", nullable = false, length = 128)
  @Enumerated(EnumType.STRING)
  private TransactionProcessingStrategyId transactionProcessingStrategyId;

  @NotNull
  @Column(name = "overdue_days_for_npa", nullable = false)
  private Integer overdueDaysForNPA;

  @NotNull
  @Column(name = "days_in_month_type", nullable = false, length = 16)
  @Enumerated(EnumType.STRING)
  private DaysInMonthType daysInMonthType;

  @NotNull
  @Column(name = "days_in_year_type", nullable = false, length = 32)
  @Enumerated(EnumType.STRING)
  private DaysInYearType daysInYearType;

  @Column(name = "is_interest_recalculation_enabled")
  private Boolean isInterestRecalculationEnabled;

  @NotNull
  @Column(name = "minimum_days_between_disbursal_and_first_repayment", nullable = false)
  private Integer minimumDaysBetweenDisbursalAndFirstRepayment;

  @Column(name = "can_define_installment_amount")
  private Boolean canDefineInstallmentAmount;

  @NotNull
  @Column(name = "installment_amount_in_multiples_of", nullable = false)
  private Integer installmentAmountInMultiplesOf;

  @Column(name = "reverse_overdue_days_npainterest")
  private Boolean reverseOverdueDaysNPAInterest;

  @Column(name = "can_auto_allocate_overpayments")
  private Boolean canAutoAllocateOverpayments;

  @Column(name = "in_duplum")
  private Boolean inDuplum;

  @Column(name = "auto_disburse")
  private Boolean autoDisburse;

  @Column(name = "requires_mandatory_savings")
  private Boolean requiresMandatorySavings;

  @Column(name = "requires_linked_savings_account")
  private Boolean requiresLinkedSavingsAccount;



  @Column(name = "can_use_for_top_up")
  private Boolean canUseForTopUp;

  @Column(name = "multi_disburse_loan")
  private Boolean multiDisburseLoan;

  @NotNull
  @Column(name = "max_tranche_count", nullable = false)
  private Integer maxTrancheCount;

  @Column(name = "principal_threshold_for_last_installment", precision = 10, scale = 6)
  private BigDecimal principalThresholdForLastInstallment;

  @Column(name = "hold_guarantee_funds")
  private Boolean holdGuaranteeFunds;

  @Column(name = "account_moves_out_of_npaonly_on_arrears_completion")
  private Boolean accountMovesOutOfNPAOnlyOnArrearsCompletion;

  @Column(name = "sync_expected_with_disbursement_date")
  private Boolean syncExpectedWithDisbursementDate;

  @Column(name = "repay_principal_every")
  private Integer repayPrincipalEvery;

  @Column(name = "repay_interest_every")
  private Integer repayInterestEvery;

  @Column(name = "use_recurrence_pattern")
  private Boolean useRecurrencePattern;

  @Column(name = "recalculate_interest_on_arrears")
  private Boolean recalculateInterestOnArrears;

  @Column(name = "fund_source_account_id")
  private Integer fundSourceAccountId;

  @Column(name = "loan_portfolio_account_id")
  private Integer loanPortfolioAccountId;

  @Column(name = "transfers_in_suspense_account_id")
  private Integer transfersInSuspenseAccountId;

  @Column(name = "interest_on_loan_account_id")
  private Integer interestOnLoanAccountId;

  @Column(name = "income_from_fee_account_id")
  private Integer incomeFromFeeAccountId;

  @Column(name = "income_from_penalty_account_id")
  private Integer incomeFromPenaltyAccountId;

  @Column(name = "income_from_recovery_account_id")
  private Integer incomeFromRecoveryAccountId;

  @Column(name = "write_off_account_id")
  private Integer writeOffAccountId;

  @Column(name = "overpayment_liability_account_id")
  private Integer overpaymentLiabilityAccountId;

  @Column(name = "receivable_interest_account_id")
  private Integer receivableInterestAccountId;

  @Column(name = "receivable_fee_account_id")
  private Integer receivableFeeAccountId;

  @Column(name = "receivable_penalty_account_id")
  private Integer receivablePenaltyAccountId;

  @Column(name = "interest_write_off_account_id")
  private Integer interestWriteOffAccountId;

  @Column(name = "fee_write_off_account_id")
  private Integer feeWriteOffAccountId;

  @Column(name = "penalty_write_off_account_id")
  private Integer penaltyWriteOffAccountId;

  @Column(name = "suspended_interest_income_account_id")
  private Integer suspendedInterestIncomeAccountId;


  @NotNull
  @Column(name = "digits_after_decimal", nullable = false)
  private Integer digitsAfterDecimal;

  @Column(name = "in_multiples_of")
  private Integer inMultiplesOf;

  @Column(name = "floating_rates_id")
  private Integer floatingRatesId;

  @Column(name = "interest_rate_differential", precision = 10, scale = 6)
  private BigDecimal interestRateDifferential;

  @Column(name = "min_differential_lending_rate", precision = 10, scale = 6)
  private BigDecimal minDifferentialLendingRate;

  @Column(name = "max_differential_lending_rate", precision = 10, scale = 6)
  private BigDecimal maxDifferentialLendingRate;

  @Column(name = "default_differential_lending_rate", precision = 10, scale = 6)
  private BigDecimal defaultDifferentialLendingRate;

  @Column(name = "first_repayment_offset_period")
  private Integer firstRepaymentOffsetPeriod;

  @Column(name = "grace_on_principal_payment")
  private Integer graceOnPrincipalPayment;

  @Column(name = "grace_on_interest_payment")
  private Integer graceOnInterestPayment;

  @Column(name = "grace_on_interest_charged")
  private Integer graceOnInterestCharged;

  @Column(name = "grace_on_principal_and_interest_payment")
  private Boolean graceOnPrincipalAndInterestPayment;

  @Column(name = "grace_on_arrears_ageing")
  private Boolean graceOnArrearsAgeing;

  @Column(name = "interest_recalculation_compounding_method", length = 32)
  @Enumerated(EnumType.STRING)
  private InterestRecalculationCompoundingMethod interestRecalculationCompoundingMethod;

  @Column(name = "reschedule_strategy_method", length = 64)
  @Enumerated(EnumType.STRING)
  private RescheduleStrategyMethod rescheduleStrategyMethod;

  @Column(name = "recalculation_rest_frequency_type", length = 64)
  @Enumerated(EnumType.STRING)
  private RecalculationRestFrequencyType recalculationRestFrequencyType;

  @Column(name = "pre_closure_interest_calculation_strategy", length = 64)
  @Enumerated(EnumType.STRING)
  private PreClosureInterestCalculationStrategy preClosureInterestCalculationStrategy;

  @Column(name = "mandatory_guarantee", precision = 16, scale = 6)
  private BigDecimal mandatoryGuarantee;

  @Column(name = "minimum_guarantee_from_own_funds", precision = 16, scale = 6)
  private BigDecimal minimumGuaranteeFromOwnFunds;

  @Column(name = "minimum_guarantee_from_guarantor", precision = 16, scale = 6)
  private BigDecimal minimumGuaranteeFromGuarantor;

  @Column(name = "split_interest_among_guarantors")
  private Boolean splitInterestAmongGuarantors;

  @Column(name = "payment_type_id")
  private Integer paymentTypeId;

  @Size(max = 64)
  @Column(name = "check_number", length = 64)
  private String checkNumber;

  @Size(max = 64)
  @Column(name = "receipt_number", length = 64)
  private String receiptNumber;

  @Column(name = "restrict_savings_product_id")
  private Integer restrictSavingsProductId;

  @Size(max = 32)
  @Column(name = "mandatory_savings_method", length = 32)
  private String mandatorySavingsMethod;

  @Column(name = "mandatory_savings_percentage", precision = 10, scale = 6)
  private BigDecimal mandatorySavingsPercentage;

  @ManyToMany
  @JoinTable(name = "loan_product_related_charge", joinColumns = @JoinColumn(name = "loan_product_id"), inverseJoinColumns = @JoinColumn(name = "loan_charge_product_id"))
  private List<LoanChargeProductEntity> charges = new ArrayList<>();

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "loanProduct", orphanRemoval = true, fetch = FetchType.EAGER)
  private List<LoanProductPaymentAllocationRuleEntity> paymentAllocationRules = new ArrayList<>();

}