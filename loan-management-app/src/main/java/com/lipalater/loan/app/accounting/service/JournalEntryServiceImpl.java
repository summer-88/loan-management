package com.lipalater.loan.app.accounting.service;

import com.lipalater.loan.api.accounting.JournalEntryService;
import com.lipalater.loan.app.accounting.command.CreateJournalBalanceEntryCommand;
import com.lipalater.loan.app.accounting.command.CreateJournalEntryCommand;
import com.lipalater.loan.app.accounting.command.CreateJournalReversalEntryCommand;
import com.lipalater.loan.app.accounting.executor.query.JournalEntryQueryExecutor;
import com.lipalater.loan.app.accounting.executor.query.JournalOpeningBalanceQueryExecutor;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.dto.accounting.journal.JournalEntryDTO;
import com.lipalater.loan.dto.accounting.journal.JournalEntryListQry;
import com.lipalater.loan.dto.accounting.journal.JournalResultDTO;
import com.lipalater.loan.dto.accounting.journal.OpeningBalanceDTO;
import com.lipalater.loan.dto.accounting.journal.PostJournalEntryRequest;
import com.lipalater.loan.dto.accounting.journal.PostJournalEntryReversalRequest;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.JournalEntryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JournalEntryServiceImpl implements JournalEntryService {

  private final SynchronousCommandProcessingService<CreateJournalEntryCommand, JournalResultDTO> create;

  private final SynchronousCommandProcessingService<CreateJournalReversalEntryCommand, JournalResultDTO> createReversal;

  private final SynchronousCommandProcessingService<CreateJournalBalanceEntryCommand, JournalResultDTO> createBalance;

  private final JournalEntryQueryExecutor journalEntryQueryExecutor;

  private final JournalEntryMapper glAccountMapper;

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
      PostJournalEntryReversalRequest postJournalEntryReversalRequest) {
    return createReversal.processAndLogCommand(
        new CreateJournalReversalEntryCommand(postJournalEntryReversalRequest));
  }

  @Override
  public SingleResponse<JournalResultDTO> defineOpeningBalance(
      PostJournalEntryRequest postJournalEntryRequest) {
    return createBalance.processAndLogCommand(
        new CreateJournalBalanceEntryCommand(postJournalEntryRequest));
  }

  @Override
  public SingleResponse<OpeningBalanceDTO> retrieveOpeningBalance(Long officeId,
      String currencyCode) {
    return SingleResponse.of(glAccountMapper.toOpeningBalanceDTO(
        journalOpeningBalanceQueryExecutor.find(officeId, currencyCode)));
  }
}
