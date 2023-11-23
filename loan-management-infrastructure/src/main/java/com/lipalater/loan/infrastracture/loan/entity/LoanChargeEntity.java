package com.lipalater.loan.infrastracture.loan.entity;

import com.lipalater.loan.domain.loan.enums.ChargeCalculationType;
import com.lipalater.loan.domain.loan.enums.ChargePaymentMode;
import com.lipalater.loan.domain.loan.enums.ChargeTimeType;
import com.lipalater.loan.infrastracture.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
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
@Table(name = "loan_charge")
public class LoanChargeEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = -8235184225339239181L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @NotNull
  @Column(name = "loan_id", nullable = false)
  private Integer loanId;

  @NotNull
  @Column(name = "charge_id", nullable = false)
  private Integer chargeId;

  @Size(max = 8)
  @Column(name = "charge_name", length = 8)
  private String chargeName;

  @Column(name = "amount", precision = 16, scale = 6)
  private BigDecimal amount;

  @Column(name = "amount_paid", precision = 16, scale = 6)
  private BigDecimal amountPaid;

  @Column(name = "amount_waived", precision = 16, scale = 6)
  private BigDecimal amountWaived;

  @Column(name = "amount_written_off", precision = 16, scale = 6)
  private BigDecimal amountWrittenOff;

  @Column(name = "amount_outstanding", precision = 16, scale = 6)
  private BigDecimal amountOutstanding;

  @Column(name = "amount_or_percentage", precision = 16, scale = 6)
  private BigDecimal amountOrPercentage;

  @Column(name = "penalty")
  private Boolean penalty;

  @Enumerated(EnumType.STRING)
  @Column(name = "charge_time_type", length = 64)
  private ChargeTimeType chargeTimeType;

  @Enumerated(EnumType.STRING)
  @Column(name = "charge_calculation_type", length = 64)
  private ChargeCalculationType chargeCalculationType;

  @Enumerated(EnumType.STRING)
  @Column(name = "charge_payment_mode", length = 64)
  private ChargePaymentMode chargepaymentmode;

  @NotNull
  @Column(name = "percentage", nullable = false)
  private Integer percentage;

  @Column(name = "amount_percentage_applied_to", precision = 16, scale = 6)
  private BigDecimal amountPercentageAppliedTo;

  @Size(max = 8)
  @Column(name = "currency_code", length = 16)
  private String currencyCode;

  @Column(name = "due_date")
  private LocalDate dueDate;

}