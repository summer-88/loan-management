package com.lipalater.loan.app.accounting.service;

import com.lipalater.loan.api.accounting.GLAccountService;
import com.lipalater.loan.app.accounting.executor.GLAccountDeleteCmdExe;
import com.lipalater.loan.app.accounting.executor.GLAccountSaveCmdExe;
import com.lipalater.loan.app.accounting.executor.query.GLAccountQueryExecutor;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountDTO;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountListQry;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountSaveCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.CommonDeleteCommand;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastracture.accounting.mapper.GLAccountMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GLAccountServiceImpl implements GLAccountService {

  private final GLAccountSaveCmdExe glAccountSaveCmdExe;

  private final GLAccountMapper glAccountMapper;

  private final GLAccountQueryExecutor glAccountQueryExecutor;

  private final GLAccountDeleteCmdExe glAccountDeleteCmdExe;

  @Override
  public SingleResponse<Result> saveGLAccount(GLAccountSaveCommand glAccountSaveCommand) {
    return glAccountSaveCmdExe.execute(glAccountSaveCommand);
  }

  @Override
  public SingleResponse<GLAccountDTO> retrieveAccount(Long id) {
    return SingleResponse.of(glAccountMapper.toDTO(glAccountQueryExecutor.find(id)));
  }

  @Override
  public PageResponse<GLAccountDTO> retrieveAllAccounts(GLAccountListQry glAccountListQry) {
    PageResponse<GLAccount> pageResponse = glAccountQueryExecutor.page(glAccountListQry);

    return PageResponse.of(glAccountMapper.toDTOList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }

  @Override
  public SingleResponse<Result> delete(Long id) {
    return glAccountDeleteCmdExe.execute(CommonDeleteCommand.builder().id(id).build());
  }
}
