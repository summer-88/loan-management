package com.lipalater.loan.api.accounting;

import com.lipalater.loan.dto.accounting.journal.JournalEntryDTO;
import com.lipalater.loan.dto.accounting.journal.JournalEntryListQry;
import com.lipalater.loan.dto.accounting.journal.JournalEntryReversalCommand;
import com.lipalater.loan.dto.accounting.journal.JournalEntrySaveCommand;
import com.lipalater.loan.dto.accounting.pojo.JournalResult;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface JournalEntryService {

  SingleResponse<JournalResult> saveGLJournalEntry(JournalEntrySaveCommand journalEntrySaveCommand);

  SingleResponse<JournalEntryDTO> retrieveJournalEntry(Long id);

  PageResponse<JournalEntryDTO> retrieveAllJournalEntry(JournalEntryListQry journalEntryListQry);

  SingleResponse<JournalResult> saveReversalJournalEntry(
      JournalEntryReversalCommand journalEntryReversalCommand);

  SingleResponse<JournalResult> defineOpeningBalance(
      JournalEntrySaveCommand journalEntrySaveCommand);
}
