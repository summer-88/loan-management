package com.lipalater.loan.infrastracture.loan.entity;

import com.lipalater.loan.domain.loan.enums.ChargeAppliesTo;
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
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.math.BigDecimal;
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
@Table(name = "loan_charge_product")
public class LoanChargeProductEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 5744048395274163515L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  private Integer id;

  @Size(max = 255)
  @NotBlank
  @Column(name = "name", nullable = false)
  private String name;

  @NotNull
  @Column(name = "active", nullable = false)
  private Boolean active;

  @NotNull
  @Column(name = "penalty", nullable = false)
  private Boolean penalty;

  @NotNull
  @Column(name = "allowed_override", nullable = false)
  private Boolean allowedOverride;

  @Size(max = 16)
  @NotBlank
  @Column(name = "currency_code", nullable = false, length = 16)
  private String currencyCode;

  @NotNull
  @Column(name = "amount", nullable = false, precision = 16, scale = 6)
  private BigDecimal amount;

  @Size(max = 64)
  @Enumerated(EnumType.STRING)
  @Column(name = "charge_time_type", length = 64)
  private ChargeTimeType chargeTimeType;

  @Size(max = 64)
  @Enumerated(EnumType.STRING)
  @Column(name = "charge_applies_to", length = 64)
  private ChargeAppliesTo chargeAppliesTo;

  @Size(max = 64)
  @Enumerated(EnumType.STRING)
  @Column(name = "charge_calculation_type", length = 64)
  private ChargeCalculationType chargeCalculationType;

  @Size(max = 64)
  @Enumerated(EnumType.STRING)
  @Column(name = "charge_payment_mode", length = 64)
  private ChargePaymentMode chargePaymentMode;
}