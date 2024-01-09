package com.lipalater.loan.app.accounting.service;

import com.lipalater.loan.api.accounting.FinancialActivityAccountService;
import com.lipalater.loan.app.accounting.command.CreateFinancialActivityAccountCommand;
import com.lipalater.loan.app.accounting.command.DeleteFinancialActivityAccountCommand;
import com.lipalater.loan.app.accounting.command.UpdateFinancialActivityAccountCommand;
import com.lipalater.loan.app.accounting.executor.query.FinancialActivityAccountQueryExecutor;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.dto.accounting.financial.PostFinancialActivityAccountRequest;
import com.lipalater.loan.dto.accounting.financial.PutFinancialActivityAccountRequest;
import com.lipalater.loan.dto.accounting.journal.FinancialActivityAccountDTO;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.FinancialActivityAccountMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FinancialActivityAccountServiceImpl implements FinancialActivityAccountService {

  private final FinancialActivityAccountMapper financialActivityAccountMapper;

  private final FinancialActivityAccountQueryExecutor financialActivityAccountQueryExecutor;

  private final SynchronousCommandProcessingService<CreateFinancialActivityAccountCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdateFinancialActivityAccountCommand, Result> update;

  private final SynchronousCommandProcessingService<DeleteFinancialActivityAccountCommand, Result> delete;

  @Override
  public SingleResponse<Result> createFinancialActivityAccount(
      PostFinancialActivityAccountRequest postFinancialActivityAccountRequest) {
    return create.processAndLogCommand(
        new CreateFinancialActivityAccountCommand(postFinancialActivityAccountRequest));
  }

  @Override
  public SingleResponse<Result> updateFinancialActivityAccount(Long id,
      PutFinancialActivityAccountRequest putFinancialActivityAccountRequest) {
    return update.processAndLogCommand(
        new UpdateFinancialActivityAccountCommand(id, putFinancialActivityAccountRequest));
  }

  @Override
  public SingleResponse<FinancialActivityAccountDTO> retrieveFinancialActivityAccount(Long id) {
    return SingleResponse.of(
        financialActivityAccountMapper.toDTO(financialActivityAccountQueryExecutor.find(id)));
  }

  @Override
  public MultiResponse<FinancialActivityAccountDTO> retrieveAllFinancialActivityAccount() {
    return MultiResponse.of(
        financialActivityAccountMapper.toDTOList(financialActivityAccountQueryExecutor.list()));
  }

  @Override
  public SingleResponse<Result> delete(Long id) {
    return delete.processAndLogCommand(
        new DeleteFinancialActivityAccountCommand(id));
  }
}
