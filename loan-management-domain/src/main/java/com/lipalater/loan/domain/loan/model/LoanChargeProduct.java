package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.loan.product.enums.ChargeAppliesTo;
import com.lipalater.loan.dto.loan.product.enums.ChargeCalculationType;
import com.lipalater.loan.dto.loan.product.enums.ChargePaymentMode;
import com.lipalater.loan.dto.loan.product.enums.ChargeTimeType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.math.BigDecimal;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class LoanChargeProduct extends AuditableModel implements Entity<LoanChargeProduct, Long> {

  @Serial
  private static final long serialVersionUID = 2968417989949994230L;

  @Size(max = 255)
  @NotBlank
  private String name;

  @NotNull
  private BigDecimal amount;

  @Size(max = 16)
  @NotBlank
  private Currency currency;

  @Size(max = 64)
  private ChargeAppliesTo chargeAppliesTo;

  @Size(max = 64)
  private ChargeTimeType chargeTimeType;

  @Size(max = 64)
  private ChargeCalculationType chargeCalculationType;

  @Size(max = 64)
  private ChargePaymentMode chargePaymentMode;

  @NotNull
  private boolean active;

  @NotNull
  private boolean penalty;

  @NotNull
  private boolean allowedOverride;

  private BigDecimal minCap;

  private BigDecimal maxCap;

  public LoanChargeProduct() {
  }

  private LoanChargeProduct(String name, BigDecimal amount, Currency currency,
      ChargeAppliesTo chargeAppliesTo, ChargeTimeType chargeTimeType,
      ChargeCalculationType chargeCalculationType, ChargePaymentMode chargePaymentMode,
      boolean active, boolean penalty, boolean allowedOverride) {
    this.name = name;
    this.amount = amount;
    this.currency = currency;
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

  public static LoanChargeProduct loanChargeProduct(
      String name, BigDecimal amount, Currency currency,
      ChargeAppliesTo chargeAppliesTo, ChargeTimeType chargeTimeType,
      ChargeCalculationType chargeCalculationType, ChargePaymentMode chargePaymentMode,
      boolean active, boolean penalty, boolean allowedOverride) {
    return new LoanChargeProduct(name, amount, currency, chargeAppliesTo, chargeTimeType,
        chargeCalculationType, chargePaymentMode, active, penalty, allowedOverride);
  }

  public boolean isLoanCharge() {
    return this.chargeAppliesTo.isLoanCharge();
  }

  public boolean isAllowedLoanChargeTime() {
    return this.chargeTimeType.isAllowedLoanChargeTime();
  }

  @Override
  public Long id() {
    return getId();
  }

}
