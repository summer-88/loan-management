package com.lipalater.loan.app.accounting.service;

import com.lipalater.loan.api.accounting.FinancialActivityAccountService;
import com.lipalater.loan.app.accounting.executor.FinancialActivityAccountDeleteCmdExe;
import com.lipalater.loan.app.accounting.executor.FinancialActivityAccountSaveCmdExe;
import com.lipalater.loan.app.accounting.executor.query.FinancialActivityAccountQueryExecutor;
import com.lipalater.loan.dto.accounting.journal.FinancialActivityAccountDTO;
import com.lipalater.loan.dto.accounting.journal.FinancialActivityAccountSaveCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.CommonDeleteCommand;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.FinancialActivityAccountMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FinancialActivityAccountServiceImpl implements FinancialActivityAccountService {

  private final FinancialActivityAccountSaveCmdExe financialActivityAccountSaveCmdExe;

  private final FinancialActivityAccountMapper financialActivityAccountMapper;

  private final FinancialActivityAccountQueryExecutor financialActivityAccountQueryExecutor;

  private final FinancialActivityAccountDeleteCmdExe financialActivityAccountDeleteCmdExe;

  @Override
  public SingleResponse<Result> saveFinancialActivityAccount(
      FinancialActivityAccountSaveCommand financialActivityAccountSaveCommand) {
    return financialActivityAccountSaveCmdExe.execute(financialActivityAccountSaveCommand);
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
    return financialActivityAccountDeleteCmdExe.execute(
        CommonDeleteCommand.builder().id(id).build());
  }
}
