package com.lipalater.loan.api.accounting;

import com.lipalater.loan.dto.accounting.journal.JournalEntryDTO;
import com.lipalater.loan.dto.accounting.journal.JournalEntryListQry;
import com.lipalater.loan.dto.accounting.journal.JournalEntryReversalCommand;
import com.lipalater.loan.dto.accounting.journal.JournalEntrySaveCommand;
import com.lipalater.loan.dto.accounting.journal.JournalResultDTO;
import com.lipalater.loan.dto.accounting.journal.OpeningBalanceDTO;
import com.lipalater.loan.dto.accounting.journal.PostJournalEntryRequest;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface JournalEntryService {

  SingleResponse<JournalResultDTO> createGLJournalEntry(
      PostJournalEntryRequest postJournalEntryRequest);

  SingleResponse<JournalEntryDTO> retrieveJournalEntry(Long id);

  PageResponse<JournalEntryDTO> retrieveAllJournalEntry(JournalEntryListQry journalEntryListQry);

  SingleResponse<JournalResultDTO> saveReversalJournalEntry(
      JournalEntryReversalCommand journalEntryReversalCommand);

  SingleResponse<JournalResultDTO> defineOpeningBalance(
      JournalEntrySaveCommand journalEntrySaveCommand);

  SingleResponse<OpeningBalanceDTO> retrieveOpeningBalance(Long officeId, String currencyCode);
}
