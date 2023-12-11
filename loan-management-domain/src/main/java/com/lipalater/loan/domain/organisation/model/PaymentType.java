package com.lipalater.loan.domain.organisation.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.io.Serializable;
import lombok.Data;

@Data
public class PaymentType extends AuditableModel implements Entity<PaymentType, Long>,
    Serializable {

  @Serial
  private static final long serialVersionUID = 6425715611240065685L;

  private Long id;

  private String name;

  private String description;

  private Boolean isCashPayment;

  private Integer position;

  @Override
  public Long id() {
    return id;
  }
}
