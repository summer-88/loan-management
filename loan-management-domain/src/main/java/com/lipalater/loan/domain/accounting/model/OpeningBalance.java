package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.shared.Entity;
import java.io.Serial;
import java.time.LocalDate;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class OpeningBalance extends AuditableModel implements Entity<OpeningBalance, Long> {

  @Serial
  private static final long serialVersionUID = -4050500285943730432L;

  private Office office;

  private LocalDate transactionDate;

  private GLAccount contraAccount;

  private List<JournalEntry> assetAccountOpeningBalances;

  private List<JournalEntry> liabilityAccountOpeningBalances;

  private List<JournalEntry> incomeAccountOpeningBalances;

  private List<JournalEntry> equityAccountOpeningBalances;

  private List<JournalEntry> expenseAccountOpeningBalances;

  @Override
  public Long id() {
    return getId();
  }
}
