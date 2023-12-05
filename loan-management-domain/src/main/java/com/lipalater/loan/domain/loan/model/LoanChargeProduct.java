package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.loan.enums.ChargeAppliesTo;
import com.lipalater.loan.domain.loan.enums.ChargeCalculationType;
import com.lipalater.loan.domain.loan.enums.ChargePaymentMode;
import com.lipalater.loan.domain.loan.enums.ChargeTimeType;
import com.lipalater.loan.domain.shared.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@EqualsAndHashCode(callSuper = true)
public class LoanChargeProduct extends AuditableModel implements Entity<LoanChargeProduct, Long>,
    Serializable {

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
  private Boolean active;

  @NotNull
  private Boolean penalty;

  @NotNull
  private Boolean allowedOverride;

  @Override
  public Long id() {
    return getId();
  }
}
