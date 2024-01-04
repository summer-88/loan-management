package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.dto.loan.product.enums.ChargeCalculationType;
import com.lipalater.loan.dto.loan.product.enums.ChargePaymentMode;
import com.lipalater.loan.dto.loan.product.enums.ChargeTimeType;
import com.lipalater.loan.infrastructure.common.entity.AuditableEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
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
@Table(name = "m_loan_charge", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"external_id"}, name = "external_id")})
public class LoanChargeEntity extends AuditableEntity {

  @Serial
  private static final long serialVersionUID = -8235184225339239181L;

  @ManyToOne(optional = false)
  @JoinColumn(name = "loan_id", referencedColumnName = "id", nullable = false)
  private LoanEntity loan;

  @ManyToOne(optional = false)
  @JoinColumn(name = "charge_id", referencedColumnName = "id", nullable = false)
  private ChargeProductEntity charge;

  @Enumerated(EnumType.STRING)
  @Column(name = "charge_time_enum", nullable = false)
  private ChargeTimeType chargeTime;

  @Column(name = "due_for_collection_as_of_date")
  private LocalDate dueDate;

  @Enumerated(EnumType.STRING)
  @Column(name = "charge_calculation_enum")
  private ChargeCalculationType chargeCalculation;

  @Enumerated(EnumType.STRING)
  @Column(name = "charge_payment_mode_enum")
  private ChargePaymentMode chargePaymentMode;

  @Column(name = "calculation_percentage", scale = 6, precision = 19, nullable = true)
  private BigDecimal percentage;

  @Column(name = "calculation_on_amount", scale = 6, precision = 19, nullable = true)
  private BigDecimal amountPercentageAppliedTo;

  @Column(name = "charge_amount_or_percentage", scale = 6, precision = 19, nullable = false)
  private BigDecimal amountOrPercentage;

  @Column(name = "amount", scale = 6, precision = 19, nullable = false)
  private BigDecimal amount;

  @Column(name = "amount_paid_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal amountPaid;

  @Column(name = "amount_waived_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal amountWaived;

  @Column(name = "amount_writtenoff_derived", scale = 6, precision = 19, nullable = true)
  private BigDecimal amountWrittenOff;

  @Column(name = "amount_outstanding_derived", scale = 6, precision = 19, nullable = false)
  private BigDecimal amountOutstanding;

  @Column(name = "is_penalty", nullable = false)
  private boolean penaltyCharge = false;

  @Column(name = "is_paid_derived", nullable = false)
  private boolean paid = false;

  @Column(name = "waived", nullable = false)
  private boolean waived = false;

  @Column(name = "min_cap", scale = 6, precision = 19, nullable = true)
  private BigDecimal minCap;

  @Column(name = "max_cap", scale = 6, precision = 19, nullable = true)
  private BigDecimal maxCap;

  @OneToMany(cascade = CascadeType.ALL, mappedBy = "loanCharge", orphanRemoval = true, fetch = FetchType.EAGER)
  private Set<LoanInstallmentChargeEntity> loanInstallmentCharge = new HashSet<>();

  @Column(name = "is_active", nullable = false)
  private boolean active = true;

  @Column(name = "external_id")
  private String externalId;

  @OneToOne(mappedBy = "loanCharge", cascade = CascadeType.ALL, optional = true, orphanRemoval = true, fetch = FetchType.EAGER)
  private LoanOverdueInstallmentChargeEntity overdueInstallmentCharge;

  @OneToOne(mappedBy = "loanCharge", cascade = CascadeType.ALL, optional = true, orphanRemoval = true, fetch = FetchType.EAGER)
  private LoanTrancheDisbursementChargeEntity loanTrancheDisbursementCharge;

  @OneToMany(mappedBy = "loanCharge", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
  private Set<LoanChargePaidByEntity> loanChargePaidBySet;

}