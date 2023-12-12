package com.lipalater.loan.domain.customer.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.customer.enums.IdentifierType;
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
public class CustomerIdentification extends AuditableModel implements
    Entity<CustomerIdentification, Long> {

  @Serial
  private static final long serialVersionUID = 840250984556918009L;

  private Long customerId;

  private String displayName;

  private IdentifierType identifierType;

  private String documentKey;

  private String description;

  @Override
  public Long id() {
    return getId();
  }
}
