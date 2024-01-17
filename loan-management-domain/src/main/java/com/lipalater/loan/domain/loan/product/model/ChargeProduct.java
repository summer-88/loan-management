package com.lipalater.loan.domain.loan.product.model;

import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.util.DateUtils;
import com.lipalater.loan.dto.loan.charge.PutChargeProductRequest;
import com.lipalater.loan.dto.loan.product.enums.ChargeAppliesTo;
import com.lipalater.loan.dto.loan.product.enums.ChargeCalculationType;
import com.lipalater.loan.dto.loan.product.enums.ChargePaymentMode;
import com.lipalater.loan.dto.loan.product.enums.ChargeTimeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.MonthDay;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Setter
@Getter
@ToString(callSuper = true)
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_product_charge")
public class ChargeProduct extends AuditableEntity<ChargeProduct> {

  @Serial
  private static final long serialVersionUID = 2968417989949994230L;

  @Size(max = 255)
  @NotBlank
  @Column(name = "name", nullable = false)
  private String name;

  @NotNull
  @Column(name = "amount", nullable = false, precision = 16, scale = 6)
  private BigDecimal amount;

  @Size(max = 16)
  @NotBlank
  @Column(name = "currency_code", nullable = false, length = 16)
  private String currencyCode;
  @Enumerated(EnumType.STRING)
  @Column(name = "charge_applies_to", length = 64)
  private ChargeAppliesTo chargeAppliesTo;
  @Enumerated(EnumType.STRING)
  @Column(name = "charge_time_type", length = 64)
  private ChargeTimeType chargeTimeType;
  @Enumerated(EnumType.STRING)
  @Column(name = "charge_calculation_type", length = 64)
  private ChargeCalculationType chargeCalculationType;
  @Enumerated(EnumType.STRING)
  @Column(name = "charge_payment_mode", length = 64)
  private ChargePaymentMode chargePaymentMode;
  @NotNull
  @Column(name = "active", nullable = false)
  private boolean active;
  @NotNull
  @Column(name = "penalty", nullable = false)
  private boolean penalty;
  @NotNull
  @Column(name = "allowed_override", nullable = false)
  private boolean allowedOverride;
  @Column(name = "min_cap", scale = 6, precision = 19, nullable = true)
  private BigDecimal minCap;
  @Column(name = "max_cap", scale = 6, precision = 19, nullable = true)
  private BigDecimal maxCap;
  @Column(name = "fee_on_day", nullable = true)
  private Integer feeOnDay;
  @Column(name = "fee_interval", nullable = true)
  private Integer feeInterval;
  @Column(name = "fee_on_month", nullable = true)
  private Integer feeOnMonth;
  @Column(name = "is_free_withdrawal", nullable = false)
  private boolean enableFreeWithdrawal;
  @Column(name = "is_payment_type", nullable = false)
  private boolean enablePaymentType;
  @Column(name = "free_withdrawal_charge_frequency", nullable = true)
  private Integer freeWithdrawalFrequency;
  @Column(name = "restart_frequency", nullable = true)
  private Integer restartFrequency;
  @Column(name = "restart_frequency_enum", nullable = true)
  private Integer restartFrequencyEnum;
  @ManyToOne
  @JoinColumn(name = "payment_type_id", nullable = false)
  private PaymentType paymentType;

  public ChargeProduct() {
  }

  private ChargeProduct(String name, BigDecimal amount, String currencyCode,
      ChargeAppliesTo chargeAppliesTo, ChargeTimeType chargeTimeType,
      ChargeCalculationType chargeCalculationType, ChargePaymentMode chargePaymentMode,
      boolean active, boolean penalty, boolean allowedOverride) {
    this.name = name;
    this.amount = amount;
    this.currencyCode = currencyCode;
    this.chargeAppliesTo = chargeAppliesTo;
    this.chargeTimeType = chargeTimeType;
    this.chargeCalculationType = chargeCalculationType;
    this.chargePaymentMode = chargePaymentMode;
    this.active = active;
    this.penalty = penalty;
    this.allowedOverride = allowedOverride;
    if (isLoanCharge()) {
      if (penalty && chargeTimeType.isTimeOfDisbursement()) {
        throw new BizException("error.msg.charge.due.at.disbursement.cannot.be.penalty");
      }
      if (!penalty && chargeTimeType.isOverdueInstallment()) {
        throw new BizException("error.msg.charge.must.be.penalty");
      }
      if (!isAllowedLoanChargeTime()) {
        throw new BizException("error.msg.charge.time.type.not.allowed");
      }
    }

  }

  public static ChargeProduct loanChargeProduct(
      String name, BigDecimal amount, String currencyCode,
      ChargeAppliesTo chargeAppliesTo, ChargeTimeType chargeTimeType,
      ChargeCalculationType chargeCalculationType, ChargePaymentMode chargePaymentMode,
      boolean active, boolean penalty, boolean allowedOverride) {
    return new ChargeProduct(name, amount, currencyCode, chargeAppliesTo, chargeTimeType,
        chargeCalculationType, chargePaymentMode, active, penalty, allowedOverride);
  }

  public void updateChargeProduct(PutChargeProductRequest putChargeProductRequest) {
    this.name = putChargeProductRequest.getName();
    this.amount = putChargeProductRequest.getAmount();
    this.currencyCode = putChargeProductRequest.getCurrencyCode();
    this.chargeAppliesTo = putChargeProductRequest.getChargeAppliesTo();
    this.chargeTimeType = putChargeProductRequest.getChargeTimeType();
    this.chargeCalculationType = putChargeProductRequest.getChargeCalculationType();
    this.chargePaymentMode = putChargeProductRequest.getChargePaymentMode();
    this.active = putChargeProductRequest.isActive();
    this.penalty = putChargeProductRequest.isPenalty();
    if (isLoanCharge()) {
      if (penalty && chargeTimeType.isTimeOfDisbursement()) {
        throw new BizException("error.msg.charge.due.at.disbursement.cannot.be.penalty");
      }
      if (!penalty && chargeTimeType.isOverdueInstallment()) {
        throw new BizException("error.msg.charge.must.be.penalty");
      }
      if (!isAllowedLoanChargeTime()) {
        throw new BizException("error.msg.charge.time.type.not.allowed");
      }
    }

  }

  public boolean isLoanCharge() {
    return this.chargeAppliesTo.isLoanCharge();
  }

  public boolean isAllowedLoanChargeTime() {
    return this.chargeTimeType.isAllowedLoanChargeTime();
  }

  public boolean isOverdueInstallment() {
    return this.chargeTimeType.isOverdueInstallment();
  }

  public boolean isPercentageOfApprovedAmount() {
    return this.chargeCalculationType.isPercentageOfAmount();
  }

  public MonthDay getFeeOnMonthDay() {
    MonthDay feeOnMonthDay = null;
    if (this.feeOnDay != null && this.feeOnMonth != null) {
      feeOnMonthDay = MonthDay.now(DateUtils.getDateTimeZoneOfTenant()).withMonth(this.feeOnMonth).withDayOfMonth(this.feeOnDay);
    }
    return feeOnMonthDay;
  }
}
