package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import java.io.Serial;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@Builder
@AllArgsConstructor
public class AccountingRuleTag extends BaseModel implements Entity<AccountingRuleTag, Long> {

  @Serial
  private static final long serialVersionUID = 8312161349797901693L;

  private Long accountingRuleId;

  private Long tagId;

  private JournalEntryType journalEntryType;

  @Override
  public Long id() {
    return getId();
  }
}
