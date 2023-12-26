package com.lipalater.loan.api.accounting;

import com.lipalater.loan.dto.accounting.journal.JournalEntrySaveCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface JournalEntryService {

  SingleResponse<Result> saveGLJournalEntry(JournalEntrySaveCommand journalEntrySaveCommand);
}
