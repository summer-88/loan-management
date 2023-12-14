package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.loan.product.enums.RateAppliesTo;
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
public class Rate extends AuditableModel implements Entity<Rate, Long> {

  @Serial
  private static final long serialVersionUID = -8257338397489500665L;

  private String name;

  private BigDecimal percentage;

  private RateAppliesTo productApply;

  private Boolean active;

  private Long approveUser;

  @Override
  public Long id() {
    return getId();
  }
}
