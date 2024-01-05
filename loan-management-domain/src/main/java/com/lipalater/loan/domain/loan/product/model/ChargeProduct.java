package com.lipalater.loan.domain.loan.product.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.loan.charge.PostChargeProductRequest;
import com.lipalater.loan.dto.loan.charge.PutChargeProductRequest;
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
public class ChargeProduct extends AuditableModel implements Entity<ChargeProduct, Long> {

  @Serial
  private static final long serialVersionUID = 2968417989949994230L;

  @Size(max = 255)
  @NotBlank
  private String name;

  @NotNull
  private BigDecimal amount;

  @Size(max = 16)
  @NotBlank
  private String currencyCode;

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

  public static ChargeProduct create(PostChargeProductRequest postChargeProductRequest) {
     String name = postChargeProductRequest.getName();
     ChargeAppliesTo chargeAppliesTo = postChargeProductRequest.getChargeAppliesTo();
     String currencyCode = postChargeProductRequest.getCurrencyCode();
     BigDecimal amount = postChargeProductRequest.getAmount();
     ChargeTimeType chargeTimeType = postChargeProductRequest.getChargeTimeType();
     ChargeCalculationType chargeCalculationType = postChargeProductRequest.getChargeCalculationType();
     ChargePaymentMode chargePaymentMode = postChargeProductRequest.getChargePaymentMode();
     boolean isActive = postChargeProductRequest.isActive();
     boolean isPenalty = postChargeProductRequest.isPenalty();
     BigDecimal minCap = postChargeProductRequest.getMinCap();
     BigDecimal maxCap = postChargeProductRequest.getMaxCap();

    return null;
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

  @Override
  public Long id() {
    return getId();
  }

}
