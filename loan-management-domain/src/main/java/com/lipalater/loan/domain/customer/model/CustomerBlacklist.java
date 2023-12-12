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
public class CustomerBlacklist extends AuditableModel implements Entity<CustomerBlacklist, Long> {

  @Serial
  private static final long serialVersionUID = 2943418626294604582L;

  private IdentifierType identifierType;

  private String documentKey;

  private String note;

  private Long customerId;

  private String displayName;

  @Override
  public Long id() {
    return getId();
  }
}
