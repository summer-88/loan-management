package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.util.ArrayList;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class AccountingRule extends AuditableModel implements Entity<AccountingRule, Long> {

  @Serial
  private static final long serialVersionUID = -4473157019792710585L;

  private Long officeId;

  private String officeName;

  private String name;

  private GLAccount accountToCredit;

  private GLAccount accountToDebit;

  private String description;

  private Boolean systemDefined = Boolean.FALSE;

  private Boolean allowMultipleCredits = Boolean.FALSE;

  private Boolean allowMultipleDebits = Boolean.FALSE;

  private List<AccountingRuleTag> accountingRuleTags = new ArrayList<>();

  @Override
  public Long id() {
    return getId();
  }
}
