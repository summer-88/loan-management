package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.accounting.enums.AccountType;
import com.lipalater.loan.domain.accounting.enums.AccountUsage;
import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class GLAccount extends AuditableModel implements Entity<GLAccount, Long> {

  @Serial
  private static final long serialVersionUID = 840250984556918009L;

  private Long parentId;

  private String parentName;

  private String parentCode;

  private String name;

  private String nameDecorated;

  private String glCode;

  private Boolean disabled;

  private Boolean manualEntriesAllowed;

  private Long tagId;

  private AccountType type;

  private AccountUsage usage;

  private String description;

  private String externalId;

  private Boolean reconciliationEnabled;

  private List<GLAccount> children;

  @Override
  public Long id() {
    return getId();
  }
}
