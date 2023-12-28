package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import java.io.Serial;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class FinancialActivityAccount extends AuditableModel implements
    Entity<FinancialActivityAccount, Long> {

  @Serial
  private static final long serialVersionUID = 7282907332335043105L;

  private GLAccount glAccount;

  private FinancialActivityType financialActivityType;

  @Override
  public Long id() {
    return getId();
  }
}
