package com.lipalater.loan.infrastracture.loan.entity;

import com.lipalater.loan.domain.loan.enums.AmortizationType;
import com.lipalater.loan.domain.loan.enums.FrequencyDayOfWeekType;
import com.lipalater.loan.domain.loan.enums.FrequencyNthDayType;
import com.lipalater.loan.domain.loan.enums.FrequencyType;
import com.lipalater.loan.domain.loan.enums.InterestCalculationPeriodType;
import com.lipalater.loan.domain.loan.enums.InterestType;
import com.lipalater.loan.domain.loan.enums.LoanStatus;
import com.lipalater.loan.domain.loan.enums.LoanType;
import com.lipalater.loan.domain.loan.enums.TransactionProcessingStrategyId;
import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashSet;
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
@Table(name = "loan")
public class LoanEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 4968380345976081608L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Size(max = 64)
  @Column(name = "account_no", length = 64)
  private String accountNo;

  @Size(max = 128)
  @Column(name = "external_id", length = 128)
  private String externalId;

  @NotNull
  @Column(name = "status")
  @Enumerated(EnumType.STRING)
  private LoanStatus status;

  @Column(name = "client_id")
  private Integer clientId;

  @NotNull
  @Column(name = "product_id", nullable = false)
  private Integer productId;

  @NotNull
  @Column(name = "loan_type", nullable = false, length = 32)
  @Enumerated(EnumType.STRING)
  private LoanType loanType;

  @NotBlank
  @Size(max = 16)
  @Column(name = "currency_code", nullable = false, length = 16)
  private String currencyCode;

  @NotNull
  @Column(name = "principal", nullable = false, precision = 16, scale = 6)
  private BigDecimal principal;

  @NotNull
  @Column(name = "approved_principal", nullable = false, precision = 16, scale = 6)
  private BigDecimal approvedPrincipal;

  @NotNull
  @Column(name = "loan_term_frequency", nullable = false)
  private Integer loanTermFrequency;

  @NotNull
  @Column(name = "loan_term_frequency_type", nullable = false, length = 32)
  @Enumerated(EnumType.STRING)
  private FrequencyType loanTermFrequencyType;

  @NotNull
  @Column(name = "number_of_repayments", nullable = false)
  private Integer numberOfRepayments;

  @NotNull
  @Column(name = "repayment_every", nullable = false)
  private Integer repaymentEvery;

  @NotNull
  @Column(name = "repayment_frequency_type", nullable = false, length = 32)
  @Enumerated(EnumType.STRING)
  private FrequencyType repaymentFrequencyType;

  @Column(name = "repayment_frequency_nth_day_type", length = 32)
  @Enumerated(EnumType.STRING)
  private FrequencyNthDayType repaymentFrequencyNthDayType;

  @Column(name = "repayment_frequency_day_of_week_type", length = 32)
  @Enumerated(EnumType.STRING)
  private FrequencyDayOfWeekType repaymentFrequencyDayOfWeekType;

  @NotNull
  @Column(name = "interest_type", nullable = false, length = 32)
  @Enumerated(EnumType.STRING)
  private InterestType interestType;

  @Column(name = "interest_calculation_period_type", length = 64)
  @Enumerated(EnumType.STRING)
  private InterestCalculationPeriodType interestCalculationPeriodType;

  @NotNull
  @Column(name = "amortization_type", nullable = false, length = 32)
  @Enumerated(EnumType.STRING)
  private AmortizationType amortizationType;

  @NotNull
  @Column(name = "transaction_processing_strategy_id", nullable = false, length = 128)
  @Enumerated(EnumType.STRING)
  private TransactionProcessingStrategyId transactionProcessingStrategyId;

  @NotNull
  @Column(name = "expected_disbursement_date", nullable = false)
  private LocalDate expectedDisbursementDate;

  @NotNull
  @Column(name = "submitted_on_date", nullable = false)
  private LocalDate submittedOnDate;

  @Size(max = 512)
  @Column(name = "submitted_on_note", length = 512)
  private String submittedOnNote;

  @Column(name = "repayments_starting_from_date")
  private LocalDate repaymentsStartingFromDate;

  @Column(name = "grace_on_principal_payment")
  private Integer graceOnPrincipalPayment;

  @Column(name = "grace_on_interest_payment")
  private Integer graceOnInterestPayment;

  @Column(name = "grace_on_interest_charged")
  private Integer graceOnInterestCharged;

  @Column(name = "fund_id")
  private Integer fundId;

  @Column(name = "office_id")
  private Integer officeId;

  @Column(name = "loan_officer_id")
  private Integer loanOfficerId;

  @Column(name = "loan_purpose_id")
  private Integer loanPurposeId;

  @Column(name = "link_account_id")
  private Integer linkAccountId;

  @NotNull
  @Column(name = "allow_partial_period_interest_calculation", nullable = false)
  private Boolean allowPartialPeriodInterestCalculation = false;

  @NotNull
  @Column(name = "create_standing_instruction_at_disbursement", nullable = false)
  private Boolean createStandingInstructionAtDisbursement = false;


  @Column(name = "disbursement_date")
  private LocalDate disbursementDate;

  @ToString.Exclude
  @OneToMany(mappedBy = "loan_id", cascade = CascadeType.PERSIST, fetch = FetchType.EAGER)
  private List<LoanChargeEntity> loanChargeList;

  @OneToMany(mappedBy = "loanEntity", orphanRemoval = true)
  private Set<LoanChargeEntity> loanChargeEntities = new LinkedHashSet<>();

}