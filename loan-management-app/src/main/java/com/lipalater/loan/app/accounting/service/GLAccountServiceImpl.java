package com.lipalater.loan.app.accounting.service;

import com.lipalater.loan.api.accounting.GLAccountService;
import com.lipalater.loan.app.accounting.command.CreateGLAccountCommand;
import com.lipalater.loan.app.accounting.command.DeleteGLAccountCommand;
import com.lipalater.loan.app.accounting.command.UpdateGLAccountCommand;
import com.lipalater.loan.app.accounting.executor.GLAccountQueryExecutor;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountDTO;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountListQry;
import com.lipalater.loan.dto.accounting.glaccount.PostGLAccountRequest;
import com.lipalater.loan.dto.accounting.glaccount.PutGLAccountRequest;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.GLAccountMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GLAccountServiceImpl implements GLAccountService {

  private final GLAccountMapper glAccountMapper;

  private final GLAccountQueryExecutor glAccountQueryExecutor;

  private final SynchronousCommandProcessingService<CreateGLAccountCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdateGLAccountCommand, Result> update;

  private final SynchronousCommandProcessingService<DeleteGLAccountCommand, Result> delete;

  @Override
  @Transactional
  public SingleResponse<Result> createGLAccount(PostGLAccountRequest postGLAccountRequest) {
    return create.processAndLogCommand(
        new CreateGLAccountCommand(postGLAccountRequest));
  }

  @Override
  @Transactional
  public SingleResponse<Result> updateGLAccount(Long id, PutGLAccountRequest putGLAccountRequest) {
    return update.processAndLogCommand(
        new UpdateGLAccountCommand(id, putGLAccountRequest));
  }

  @Override
  @Transactional
  public SingleResponse<GLAccountDTO> retrieveAccount(Long id) {
    return SingleResponse.of(glAccountMapper.toDTO(glAccountQueryExecutor.find(id)));
  }

  @Override
  @Transactional
  public PageResponse<GLAccountDTO> retrieveAllAccounts(GLAccountListQry glAccountListQry) {
    PageResponse<GLAccount> pageResponse = glAccountQueryExecutor.page(glAccountListQry);

    return PageResponse.of(glAccountMapper.toDTOList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }

  @Override
  @Transactional
  public SingleResponse<Result> delete(Long id) {
    return delete.processAndLogCommand(
        new DeleteGLAccountCommand(id));
  }
}
