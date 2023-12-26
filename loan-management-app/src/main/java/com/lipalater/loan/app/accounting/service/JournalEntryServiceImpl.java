package com.lipalater.loan.app.accounting.service;

import com.lipalater.loan.api.accounting.JournalEntryService;
import com.lipalater.loan.app.accounting.executor.JournalEntrySaveCmdExe;
import com.lipalater.loan.dto.accounting.journal.JournalEntrySaveCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JournalEntryServiceImpl implements JournalEntryService {

  private final JournalEntrySaveCmdExe journalEntrySaveCmdExe;

  @Override
  public SingleResponse<Result> saveGLJournalEntry(
      JournalEntrySaveCommand journalEntrySaveCommand) {
    return journalEntrySaveCmdExe.handler(journalEntrySaveCommand);
  }
}
