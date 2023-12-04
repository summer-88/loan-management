package com.lipalater.loan.infrastracture.loan.entity;

import com.lipalater.loan.domain.loan.enums.AccountingRule;
import com.lipalater.loan.domain.loan.enums.RepaymentStartDateType;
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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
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

  @OneToOne(cascade = CascadeType.ALL, mappedBy = "loanProduct", orphanRemoval = true, fetch = FetchType.EAGER)
  private LoanProductInterestRecalculationDetailsEntity loanProductInterestRecalculationDetails;

  @Column(name = "hold_guarantee_funds")
  private boolean holdGuaranteeFunds;

  @OneToOne(cascade = CascadeType.ALL, mappedBy = "loanProduct", orphanRemoval = true, fetch = FetchType.EAGER)
  private LoanProductGuaranteeDetailsEntity loanProductGuaranteeDetails;

  @OneToOne(cascade = CascadeType.ALL, mappedBy = "loanProduct", orphanRemoval = true)
  private LoanProductConfigurableAttributesEntity loanConfigurableAttributes;

  @Column(name = "principal_threshold_for_last_installment", scale = 2, precision = 5, nullable = false)
  private BigDecimal principalThresholdForLastInstallment;

  @Column(name = "account_moves_out_of_npa_only_on_arrears_completion")
  private boolean accountMovesOutOfNPAOnlyOnArrearsCompletion;

  @Column(name = "can_define_fixed_emi_amount")
  private boolean canDefineInstallmentAmount;

  @Column(name = "instalment_amount_in_multiples_of")
  private Integer installmentAmountInMultiplesOf;

  @Column(name = "is_linked_to_floating_interest_rates", nullable = false)
  private boolean isLinkedToFloatingInterestRate;

  @OneToOne(cascade = CascadeType.ALL, mappedBy = "loanProduct", orphanRemoval = true, fetch = FetchType.EAGER)
  private LoanProductFloatingRatesEntity floatingRates;

  @Column(name = "allow_variable_installments", nullable = false)
  private boolean allowVariableInstallments;

  @OneToOne(cascade = CascadeType.ALL, mappedBy = "loanProduct", orphanRemoval = true, fetch = FetchType.EAGER)
  private LoanProductVariableInstallmentConfigEntity variableInstallmentConfig;

  @Column(name = "sync_expected_with_disbursement_date")
  private boolean syncExpectedWithDisbursementDate;

  @Column(name = "can_use_for_topup", nullable = false)
  private boolean canUseForTopup = false;

  @Column(name = "fixed_principal_percentage_per_installment", scale = 2, precision = 5)
  private BigDecimal fixedPrincipalPercentagePerInstallment;

  @Column(name = "disallow_expected_disbursements", nullable = false)
  private boolean disallowExpectedDisbursements;

  @Column(name = "allow_approved_disbursed_amounts_over_applied", nullable = false)
  private boolean allowApprovedDisbursedAmountsOverApplied;

  @Column(name = "over_applied_calculation_type")
  private String overAppliedCalculationType;

  @Column(name = "over_applied_number")
  private Integer overAppliedNumber;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "delinquency_bucket_id")
  private DelinquencyBucketEntity delinquencyBucket;

  @Column(name = "enable_installment_level_delinquency", nullable = false)
  private boolean enableInstallmentLevelDelinquency = false;

  @Column(name = "due_days_for_repayment_event")
  private Integer dueDaysForRepaymentEvent;

  @Column(name = "overdue_days_for_repayment_event")
  private Integer overDueDaysForRepaymentEvent;

  @Column(name = "repayment_start_date_type_enum", nullable = false)
  private RepaymentStartDateType repaymentStartDateType;

  @ManyToMany(fetch = FetchType.LAZY)
  @JoinTable(name = "loan_product_related_rate", joinColumns = @JoinColumn(name = "loan_product_id"), inverseJoinColumns = @JoinColumn(name = "loan_product_rate_id"))
  private List<RateEntity> rates;

  @ManyToMany
  @JoinTable(name = "loan_product_related_charge", joinColumns = @JoinColumn(name = "loan_product_id"), inverseJoinColumns = @JoinColumn(name = "loan_charge_product_id"))
  private List<LoanChargeProductEntity> charges = new ArrayList<>();

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "loanProduct", orphanRemoval = true, fetch = FetchType.EAGER)
  private List<LoanProductPaymentAllocationRuleEntity> paymentAllocationRules = new ArrayList<>();

}