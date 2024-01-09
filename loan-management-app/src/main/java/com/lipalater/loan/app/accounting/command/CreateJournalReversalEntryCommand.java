package com.lipalater.loan.app.accounting.command;

import com.lipalater.loan.dto.accounting.journal.PostJournalEntryReversalRequest;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.Command;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateJournalReversalEntryCommand extends Command {

  @Serial
  private static final long serialVersionUID = 161325272353759308L;

  private final PostJournalEntryReversalRequest postJournalEntryReversalRequest;

  public CreateJournalReversalEntryCommand(
      PostJournalEntryReversalRequest postJournalEntryReversalRequest) {
    this.postJournalEntryReversalRequest = postJournalEntryReversalRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.JOURNAL_ENTRY;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.REVERSE;
  }
}

