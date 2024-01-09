package com.lipalater.loan.app.accounting.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.accounting.journal.PostJournalEntryRequest;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateJournalEntryCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = 3576886508131587474L;

  private final PostJournalEntryRequest postJournalEntryRequest;

  public CreateJournalEntryCommand(PostJournalEntryRequest postJournalEntryRequest) {
    this.postJournalEntryRequest = postJournalEntryRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.JOURNAL_ENTRY;
  }
}
