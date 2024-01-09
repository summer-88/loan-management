package com.lipalater.loan.app.accounting.service;

import com.lipalater.loan.api.accounting.JournalEntryService;
import com.lipalater.loan.app.accounting.command.CreateJournalEntryCommand;
import com.lipalater.loan.app.accounting.executor.JournalEntryReversalCmdExe;
import com.lipalater.loan.app.accounting.executor.JournalOpeningBalanceCmdExe;
import com.lipalater.loan.app.accounting.executor.query.JournalEntryQueryExecutor;
import com.lipalater.loan.app.accounting.executor.query.JournalOpeningBalanceQueryExecutor;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.dto.accounting.journal.JournalEntryDTO;
import com.lipalater.loan.dto.accounting.journal.JournalEntryListQry;
import com.lipalater.loan.dto.accounting.journal.JournalEntryReversalCommand;
import com.lipalater.loan.dto.accounting.journal.JournalEntrySaveCommand;
import com.lipalater.loan.dto.accounting.journal.JournalResultDTO;
import com.lipalater.loan.dto.accounting.journal.OpeningBalanceDTO;
import com.lipalater.loan.dto.accounting.journal.PostJournalEntryRequest;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.JournalEntryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JournalEntryServiceImpl implements JournalEntryService {

  private final SynchronousCommandProcessingService<CreateJournalEntryCommand, JournalResultDTO> create;

  private final JournalEntryQueryExecutor journalEntryQueryExecutor;

  private final JournalEntryMapper glAccountMapper;

  private final JournalEntryReversalCmdExe journalEntryReversalCmdExe;

  private final JournalOpeningBalanceCmdExe journalOpeningBalanceCmdExe;

  private final JournalOpeningBalanceQueryExecutor journalOpeningBalanceQueryExecutor;

  @Override
  public SingleResponse<JournalResultDTO> createGLJournalEntry(
      PostJournalEntryRequest postJournalEntryRequest) {
    return create.processAndLogCommand(
        new CreateJournalEntryCommand(postJournalEntryRequest));
  }

  @Override
  public SingleResponse<JournalEntryDTO> retrieveJournalEntry(Long id) {
    return SingleResponse.of(glAccountMapper.toDTO(journalEntryQueryExecutor.find(id)));
  }

  @Override
  public PageResponse<JournalEntryDTO> retrieveAllJournalEntry(
      JournalEntryListQry journalEntryListQry) {
    PageResponse<JournalEntry> pageResponse = journalEntryQueryExecutor.page(journalEntryListQry);

    return PageResponse.of(glAccountMapper.toDTOList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }

  @Override
  public SingleResponse<JournalResultDTO> saveReversalJournalEntry(
      JournalEntryReversalCommand journalEntryReversalCommand) {
    return journalEntryReversalCmdExe.execute(journalEntryReversalCommand);
  }

  @Override
  public SingleResponse<JournalResultDTO> defineOpeningBalance(
      JournalEntrySaveCommand journalEntrySaveCommand) {
    return journalOpeningBalanceCmdExe.execute(journalEntrySaveCommand);
  }

  @Override
  public SingleResponse<OpeningBalanceDTO> retrieveOpeningBalance(Long officeId,
      String currencyCode) {
    return SingleResponse.of(glAccountMapper.toOpeningBalanceDTO(
        journalOpeningBalanceQueryExecutor.find(officeId, currencyCode)));
  }
}
