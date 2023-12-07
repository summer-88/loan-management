package com.lipalater.loan.domain.customer.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.customer.enums.IdentifierType;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.io.Serializable;
import lombok.Data;

@Data
public class CustomerIdentification extends AuditableModel implements
    Entity<CustomerIdentification, Long>,
    Serializable {

  @Serial
  private static final long serialVersionUID = 840250984556918009L;

  private Long id;

  private Long customerId;

  private String displayName;

  private IdentifierType identifierType;

  private String documentKey;

  private String description;

  @Override
  public Long id() {
    return id;
  }
}
