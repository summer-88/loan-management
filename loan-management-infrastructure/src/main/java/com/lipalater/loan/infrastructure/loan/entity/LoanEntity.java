package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.dto.accounting.enums.AccountType;
import com.lipalater.loan.dto.loan.enums.LoanStatus;
import com.lipalater.loan.dto.loan.enums.LoanSubStatus;
import com.lipalater.loan.dto.loan.product.enums.PeriodFrequencyType;
import com.lipalater.loan.dto.loan.product.enums.TransactionProcessingStrategy;
import com.lipalater.loan.infrastructure.common.entity.AuditableEntity;
import com.lipalater.loan.infrastructure.customer.entity.CustomerEntity;
import com.lipalater.loan.infrastructure.organisation.entity.StaffEntity;
import com.lipalater.loan.infrastructure.organisation.entity.UserEntity;
import com.lipalater.loan.infrastructure.system.entity.CodeValueEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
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
@Table(name = "m_loan", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"account_no"}, name = "loan_account_no_UNIQUE"),
    @UniqueConstraint(columnNames = {"external_id"}, name = "loan_external_id_UNIQUE")})
public class LoanEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = 4968380345976081608L;

  @Column(name = "account_no", length = 20, unique = true, nullable = false)
  private String accountNumber;

  @Column(name = "external_id")
  private String externalId;

  @ManyToOne
  @JoinColumn(name = "client_id", nullable = true)
  private CustomerEntity client;

  @Enumerated(EnumType.STRING)
  @Column(name = "loan_type", nullable = false)
  private AccountType loanType;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "product_id", nullable = false)
  private LoanProductEntity loanProduct;

  @ManyToOne(optional = true, fetch = FetchType.EAGER)
  @JoinColumn(name = "fund_id", nullable = true)
  private FundEntity fund;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "loan_officer_id", nullable = true)
  private StaffEntity loanOfficer;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "loanpurpose_cv_id", nullable = true)
  private CodeValueEntity loanPurpose;

  @Enumerated(EnumType.STRING)
  @Column(name = "loan_transaction_strategy", nullable = true)
  private TransactionProcessingStrategy transactionProcessingStrategy;

  @Embedded
  private LoanProductRelatedDetailEntity loanRepaymentScheduleDetail;

  @Column(name = "term_frequency", nullable = false)
  private Integer termFrequency;

  @Column(name = "term_period_frequency", nullable = false)
  @Enumerated(EnumType.STRING)
  private PeriodFrequencyType termPeriodFrequencyType;

  @Column(name = "loan_status", nullable = false)
  @Enumerated(EnumType.STRING)
  private LoanStatus loanStatus;

  @Column(name = "sync_disbursement_with_meeting", nullable = true)
  private Boolean syncDisbursementWithMeeting;

  // loan application states
  @Column(name = "submittedon_date")
  private LocalDate submittedOnDate;
  @Column(name = "rejectedon_date")
  private LocalDate rejectedOnDate;

  @ManyToOne(optional = true, fetch = FetchType.LAZY)
  @JoinColumn(name = "rejectedon_userid", nullable = true)
  private UserEntity rejectedBy;

  @Column(name = "withdrawnon_date")
  private LocalDate withdrawnOnDate;

  @ManyToOne(optional = true, fetch = FetchType.LAZY)
  @JoinColumn(name = "withdrawnon_userid", nullable = true)
  private UserEntity withdrawnBy;

  @Column(name = "approvedon_date")
  private LocalDate approvedOnDate;

  @ManyToOne(optional = true, fetch = FetchType.LAZY)
  @JoinColumn(name = "approvedon_userid", nullable = true)
  private UserEntity approvedBy;

  @Column(name = "expected_disbursedon_date")
  private LocalDate expectedDisbursementDate;

  @Column(name = "disbursedon_date")
  private LocalDate actualDisbursementDate;

  @ManyToOne(optional = true, fetch = FetchType.LAZY)
  @JoinColumn(name = "disbursedon_userid", nullable = true)
  private UserEntity disbursedBy;

  @Column(name = "closedon_date")
  private LocalDate closedOnDate;

  @ManyToOne(optional = true, fetch = FetchType.LAZY)
  @JoinColumn(name = "closedon_userid", nullable = true)
  private UserEntity closedBy;

  @Column(name = "writtenoffon_date")
  private LocalDate writtenOffOnDate;

  @Column(name = "rescheduledon_date")
  private LocalDate rescheduledOnDate;

  @ManyToOne(optional = true, fetch = FetchType.LAZY)
  @JoinColumn(name = "rescheduledon_userid", nullable = true)
  private UserEntity rescheduledByUser;

  @Column(name = "expected_maturedon_date")
  private LocalDate expectedMaturityDate;

  @Column(name = "maturedon_date")
  private LocalDate actualMaturityDate;

  @Column(name = "expected_firstrepaymenton_date")
  private LocalDate expectedFirstRepaymentOnDate;

  @Column(name = "interest_calculated_from_date")
  private LocalDate interestChargedFromDate;

  @Column(name = "total_overpaid_derived", scale = 6, precision = 19)
  private BigDecimal totalOverpaid;

  @Column(name = "loan_counter")
  private Integer loanCounter;

  @Column(name = "loan_product_counter")
  private Integer loanProductCounter;

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "loan", orphanRemoval = true, fetch = FetchType.LAZY)
  private Set<LoanChargeEntity> charges = new HashSet<>();

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "loan", orphanRemoval = true, fetch = FetchType.LAZY)
  private Set<LoanTrancheChargeEntity> trancheCharges = new HashSet<>();

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "loan", orphanRemoval = true, fetch = FetchType.LAZY)
  private Set<LoanOfficerAssignmentHistoryEntity> loanOfficerHistory = new HashSet<>();

  @OrderBy(value = "installmentNumber")
  @OneToMany(cascade = CascadeType.ALL, mappedBy = "loan", orphanRemoval = true, fetch = FetchType.LAZY)
  private List<LoanRepaymentScheduleInstallmentEntity> repaymentScheduleInstallments = new ArrayList<>();

  @OrderBy(value = "dateOf, id")
  @OneToMany(cascade = CascadeType.ALL, mappedBy = "loan", orphanRemoval = true, fetch = FetchType.LAZY)
  private List<LoanTransactionEntity> loanTransactions = new ArrayList<>();

  @Embedded
  private LoanSummaryEntity summary;

  @Column(name = "principal_amount_proposed", scale = 6, precision = 19, nullable = false)
  private BigDecimal proposedPrincipal;

  @Column(name = "approved_principal", scale = 6, precision = 19, nullable = false)
  private BigDecimal approvedPrincipal;

  @Column(name = "net_disbursal_amount", scale = 6, precision = 19, nullable = false)
  private BigDecimal netDisbursalAmount;

  @Column(name = "fixed_emi_amount", scale = 6, precision = 19, nullable = true)
  private BigDecimal fixedEmiAmount;

  @Column(name = "max_outstanding_loan_balance", scale = 6, precision = 19, nullable = true)
  private BigDecimal maxOutstandingLoanBalance;

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "loan", orphanRemoval = true, fetch = FetchType.LAZY)
  @OrderBy(value = "expectedDisbursementDate, id")
  private List<LoanDisbursementDetailsEntity> disbursementDetails = new ArrayList<>();

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "loan", orphanRemoval = true, fetch = FetchType.LAZY)
  private List<PostDatedChecksEntity> postDatedChecks = new ArrayList<>();

  @OrderBy(value = "termApplicableFrom, id")
  @OneToMany(cascade = CascadeType.ALL, mappedBy = "loan", orphanRemoval = true, fetch = FetchType.LAZY)
  private List<LoanTermVariationsEntity> loanTermVariations = new ArrayList<>();

  @Column(name = "total_recovered_derived", scale = 6, precision = 19)
  private BigDecimal totalRecovered;

  @OneToOne(cascade = CascadeType.ALL, mappedBy = "loan", optional = true, orphanRemoval = true)
  private LoanInterestRecalculationDetailsEntity loanInterestRecalculationDetails;

  @Column(name = "is_npa", nullable = false)
  private boolean isNpa;

  @Column(name = "accrued_till")
  private LocalDate accruedTill;

  @Column(name = "create_standing_instruction_at_disbursement", nullable = true)
  private Boolean createStandingInstructionAtDisbursement;

  @Column(name = "guarantee_amount_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal guaranteeAmountDerived;

  @Column(name = "interest_recalcualated_on")
  private LocalDate interestRecalculatedOn;

  @Column(name = "is_floating_interest_rate", nullable = true)
  private Boolean isFloatingInterestRate;

  @Column(name = "interest_rate_differential", scale = 6, precision = 19, nullable = true)
  private BigDecimal interestRateDifferential;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "writeoff_reason_cv_id", nullable = true)
  private CodeValueEntity writeOffReason;

  @Column(name = "loan_sub_status", nullable = true)
  @Enumerated(EnumType.STRING)
  private LoanSubStatus loanSubStatus;

  @Column(name = "is_topup", nullable = false)
  private boolean isTopup = false;

  @OneToOne(cascade = CascadeType.ALL, mappedBy = "loan", optional = true, orphanRemoval = true, fetch = FetchType.LAZY)
  private LoanTopupDetailsEntity loanTopupDetails;

  @OneToMany(fetch = FetchType.LAZY)
  @JoinTable(name = "m_loan_rate", joinColumns = @JoinColumn(name = "loan_id"), inverseJoinColumns = @JoinColumn(name = "rate_id"))
  private List<RateEntity> rates;

  @Column(name = "fixed_principal_percentage_per_installment", scale = 2, precision = 5, nullable = true)
  private BigDecimal fixedPrincipalPercentagePerInstallment;

  @OneToOne(cascade = CascadeType.ALL, mappedBy = "loan", optional = true, orphanRemoval = true, fetch = FetchType.LAZY)
  private LoanArrearsAgingEntity loanArrearsAging;
}