package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.loan.enums.ChargeOption;
import com.lipalater.loan.domain.loan.enums.ChargeType;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.loan.product.enums.ChargeAppliesTo;
import com.lipalater.loan.dto.loan.product.enums.ChargePaymentMode;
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
public class ProductCharge extends AuditableModel implements Entity<ProductCharge, Long> {

  @Serial
  private static final long serialVersionUID = 7708423126448211711L;

  private String name;

  private ChargeAppliesTo chargeAppliesTo;

  private ChargeType chargeType;

  private BigDecimal amount;

  private ChargePaymentMode chargePaymentMode;

  private ChargeOption chargeOption;

  private String currencyCode;

  private Boolean isPenalty;

  private Boolean isActive;

  private Boolean allowedToOverride;

  private BigDecimal minCap;

  private BigDecimal maxCap;

  @Override
  public Long id() {
    return getId();
  }
}
