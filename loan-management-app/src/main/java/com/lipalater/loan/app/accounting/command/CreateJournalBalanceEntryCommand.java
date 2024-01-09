package com.lipalater.loan.app.accounting.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.accounting.journal.PostJournalEntryRequest;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateJournalBalanceEntryCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = -1560606859285294193L;

  private final PostJournalEntryRequest postJournalEntryRequest;

  public CreateJournalBalanceEntryCommand(PostJournalEntryRequest postJournalEntryRequest) {
    this.postJournalEntryRequest = postJournalEntryRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.DEFINE_OPENING_BALANCE;
  }
}
