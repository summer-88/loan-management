package com.lipalater.loan.domain.loan.product.model;

import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.common.model.AuditableEntity;
import com.lipalater.loan.domain.loan.exception.ChargeDueAtDisbursementCannotBePenaltyException;
import com.lipalater.loan.domain.loan.exception.ChargeMustBePenaltyException;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.tax.entity.TaxGroup;
import com.lipalater.loan.domain.util.DateUtils;
import com.lipalater.loan.dto.loan.charge.PostChargeProductRequest;
import com.lipalater.loan.dto.loan.charge.PutChargeProductRequest;
import com.lipalater.loan.dto.loan.product.enums.ChargeAppliesTo;
import com.lipalater.loan.dto.loan.product.enums.ChargeCalculationType;
import com.lipalater.loan.dto.loan.product.enums.ChargePaymentMode;
import com.lipalater.loan.dto.loan.product.enums.ChargeTimeType;
import com.lipalater.loan.dto.loan.product.enums.PeriodFrequencyType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.ValidationException;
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

  @Column(name = "fee_on_day", nullable = true)
  private Integer feeOnDay;

  @Column(name = "fee_interval", nullable = true)
  private Integer feeInterval;

  @Column(name = "fee_on_month", nullable = true)
  private Integer feeOnMonth;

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

  @Column(name = "fee_frequency", nullable = true)
  private Integer feeFrequency;

  @Column(name = "is_free_withdrawal", nullable = false)
  private boolean enableFreeWithdrawal;

  @Column(name = "free_withdrawal_charge_frequency", nullable = true)
  private Integer freeWithdrawalFrequency;

  @Column(name = "restart_frequency", nullable = true)
  private Integer restartFrequency;

  @Enumerated(EnumType.STRING)
  @Column(name = "restart_frequency_enum", nullable = true)
  private PeriodFrequencyType restartFrequencyEnum;

  @Column(name = "is_payment_type", nullable = false)
  private boolean enablePaymentType;

  @ManyToOne
  @JoinColumn(name = "payment_type_id")
  private PaymentType paymentType;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "income_or_liability_account_id")
  private GLAccount account;

  @ManyToOne
  @JoinColumn(name = "tax_group_id")
  private TaxGroup taxGroup;

  public ChargeProduct() {
  }

  private ChargeProduct(final String name, final BigDecimal amount, final String currencyCode,
      final ChargeAppliesTo chargeAppliesTo,
      final ChargeTimeType chargeTime, final ChargeCalculationType chargeCalculationType,
      final boolean penalty, final boolean active,
      final ChargePaymentMode paymentMode, final MonthDay feeOnMonthDay, final Integer feeInterval,
      final BigDecimal minCap,
      final BigDecimal maxCap, final Integer feeFrequency, final boolean enableFreeWithdrawalCharge,
      final Integer freeWithdrawalFrequency, final Integer restartFrequency,
      final PeriodFrequencyType restartFrequencyEnum,
      final GLAccount account, final TaxGroup taxGroup, final boolean enablePaymentType,
      final PaymentType paymentType) {
    this.name = name;
    this.amount = amount;
    this.currencyCode = currencyCode;
    this.chargeAppliesTo = chargeAppliesTo;
    this.chargeTimeType = chargeTime;
    this.chargeCalculationType = chargeCalculationType;
    this.penalty = penalty;
    this.active = active;
    this.account = account;
    this.taxGroup = taxGroup;
    this.chargePaymentMode = paymentMode;

    if (isMonthlyFee() || isAnnualFee()) {
      this.feeOnMonth = feeOnMonthDay.getMonthValue();
      this.feeOnDay = feeOnMonthDay.getDayOfMonth();
    }
    this.feeInterval = feeInterval;
    this.feeFrequency = feeFrequency;

    if (isSavingsCharge()) {
      // TODO vishwas, this validation seems unnecessary as identical
      // validation is performed in the write service
      if (!isAllowedSavingsChargeTime()) {
        throw new ValidationException("not.allowed.charge.time.for.savings");
      }
      // TODO vishwas, this validation seems unnecessary as identical
      // validation is performed in the writeservice
      if (!isAllowedSavingsChargeCalculationType()) {
        throw new ValidationException("not.allowed.charge.calculation.type.for.savings");
      }

      if (!(getChargeTimeType().isWithdrawalFee()
          || getChargeTimeType().isSavingsNoActivityFee())
          && getChargeCalculationType().isPercentageOfAmount()) {
        throw new ValidationException(
            "savings.charge.calculation.type.percentage.allowed.only.for.withdrawal.or.NoActivity");
      }

      if (enableFreeWithdrawalCharge) {
        this.enableFreeWithdrawal = true;
        this.freeWithdrawalFrequency = freeWithdrawalFrequency;
        this.restartFrequency = restartFrequency;
        this.restartFrequencyEnum = restartFrequencyEnum;
      }

      if (enablePaymentType) {
        if (paymentType != null) {

          this.enablePaymentType = true;
          this.paymentType = paymentType;
        }
      }

    } else if (isLoanCharge()) {

      if (penalty && (chargeTime.isTimeOfDisbursement() || chargeTime.isTrancheDisbursement())) {
        throw new ChargeDueAtDisbursementCannotBePenaltyException(name);
      }
      if (!penalty && chargeTime.isOverdueInstallment()) {
        throw new ChargeMustBePenaltyException(name);
      }
      // TODO vishwas, this validation seems unnecessary as identical
      // validation is performed in the write service
      if (!isAllowedLoanChargeTime()) {
        throw new ValidationException("not.allowed.charge.time.for.loan");
      }
    }

    if (isPercentageOfApprovedAmount()) {
      this.minCap = minCap;
      this.maxCap = maxCap;
    }
  }

  public static ChargeProduct create(PostChargeProductRequest postChargeProductRequest,
      GLAccount account, TaxGroup taxGroup,
      PaymentType paymentType) {
    return new ChargeProduct(postChargeProductRequest.getName(),
        postChargeProductRequest.getAmount(), postChargeProductRequest.getCurrencyCode(),
        postChargeProductRequest.getChargeAppliesTo(), postChargeProductRequest.getChargeTimeType(),
        postChargeProductRequest.getChargeCalculationType(), postChargeProductRequest.isPenalty(),
        postChargeProductRequest.isActive(), postChargeProductRequest.getChargePaymentMode(),
        postChargeProductRequest.getFeeOnMonthDay(), postChargeProductRequest.getFeeInterval(),
        postChargeProductRequest.getMinCap(), postChargeProductRequest.getMaxCap(),
        postChargeProductRequest.getFeeFrequency(),
        postChargeProductRequest.isEnableFreeWithdrawal(),
        postChargeProductRequest.getFreeWithdrawalFrequency(),
        postChargeProductRequest.getRestartFrequency(),
        postChargeProductRequest.getRestartFrequencyEnum(), account, taxGroup,
        postChargeProductRequest.isEnablePaymentType(),
        paymentType);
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
        throw new ValidationException("error.msg.charge.due.at.disbursement.cannot.be.penalty");
      }
      if (!penalty && chargeTimeType.isOverdueInstallment()) {
        throw new ValidationException("error.msg.charge.must.be.penalty");
      }
      if (!isAllowedLoanChargeTime()) {
        throw new ValidationException("error.msg.charge.time.type.not.allowed");
      }
    }

  }

  public boolean isLoanCharge() {
    return this.chargeAppliesTo.isLoanCharge();
  }

  public boolean isSavingsCharge() {
    return this.chargeAppliesTo.isSavingsCharge();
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

  public boolean isMonthlyFee() {
    return this.chargeTimeType.isMonthlyFee();
  }

  public boolean isAnnualFee() {
    return this.chargeTimeType.isAnnualFee();
  }

  public boolean isAllowedSavingsChargeTime() {
    return this.chargeTimeType.isAllowedSavingsChargeTime();
  }

  public boolean isAllowedSavingsChargeCalculationType() {
    return this.chargeCalculationType.isAllowedSavingsChargeCalculationType();
  }

  public MonthDay getFeeOnMonthDay() {
    MonthDay feeOnMonthDay = null;
    if (this.feeOnDay != null && this.feeOnMonth != null) {
      feeOnMonthDay = MonthDay.now(DateUtils.getDateTimeZoneOfTenant()).withMonth(this.feeOnMonth)
          .withDayOfMonth(this.feeOnDay);
    }
    return feeOnMonthDay;
  }
}
