package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.dto.loan.product.enums.LoanTransactionType;
import com.lipalater.loan.infrastructure.accounting.entity.PaymentDetailEntity;
import com.lipalater.loan.infrastructure.common.entity.AuditableEntity;
import com.lipalater.loan.infrastructure.organisation.entity.OfficeEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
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
@Table(name = "m_loan_transaction", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"external_id"}, name = "external_id_UNIQUE")})
public class LoanTransactionEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = -1306519835499260245L;

  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_id", nullable = false)
  private LoanEntity loan;

  @ManyToOne
  @JoinColumn(name = "office_id", nullable = false)
  private OfficeEntity office;

  @ManyToOne(optional = true)
  @JoinColumn(name = "payment_detail_id", nullable = true)
  private PaymentDetailEntity paymentDetail;

  @Enumerated(EnumType.STRING)
  @Column(name = "transaction_type_enum", nullable = false)
  private LoanTransactionType typeOf;

  @Column(name = "transaction_date", nullable = false)
  private LocalDate dateOf;

  @Column(name = "submitted_on_date", nullable = false)
  private LocalDate submittedOnDate;

  @Column(name = "amount", scale = 6, precision = 19, nullable = false)
  private BigDecimal amount;

  @Column(name = "principal_portion_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal principalPortion;

  @Column(name = "interest_portion_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal interestPortion;

  @Column(name = "fee_charges_portion_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal feeChargesPortion;

  @Column(name = "penalty_charges_portion_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal penaltyChargesPortion;

  @Column(name = "overpayment_portion_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal overPaymentPortion;

  @Column(name = "unrecognized_income_portion", scale = 6, precision = 19, nullable = true)
  private BigDecimal unrecognizedIncomePortion;

  @Column(name = "is_reversed", nullable = false)
  private boolean reversed;

  @Column(name = "external_id", length = 100, nullable = true, unique = true)
  private String externalId;

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "loanTransaction", orphanRemoval = true, fetch = FetchType.EAGER)
  private Set<LoanChargePaidByEntity> loanChargesPaid = new HashSet<>();

  @Column(name = "outstanding_loan_balance_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal outstandingLoanBalance;

  @Column(name = "manually_adjusted_or_reversed", nullable = false)
  private boolean manuallyAdjustedOrReversed;

  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY, mappedBy = "loanTransaction")
  private Set<LoanCollateralManagementEntity> loanCollateralManagementSet = new HashSet<>();

  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER, mappedBy = "loanTransaction")
  private Set<LoanTransactionToRepaymentScheduleMappingEntity> loanTransactionToRepaymentScheduleMappings = new HashSet<>();

}