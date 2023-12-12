package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class PaymentType extends AuditableModel implements Entity<PaymentType, Long> {

  @Serial
  private static final long serialVersionUID = 6425715611240065685L;

  private String name;

  private String description;

  private Boolean isCashPayment;

  private Integer position;

  @Override
  public Long id() {
    return getId();
  }
}
