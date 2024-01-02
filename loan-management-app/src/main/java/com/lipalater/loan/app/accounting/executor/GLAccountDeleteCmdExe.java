package com.lipalater.loan.app.accounting.executor;

import cn.hutool.core.collection.CollUtil;
import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.CommonDeleteCommand;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GLAccountDeleteCmdExe extends
    SynchronousCommandExecutor<CommonDeleteCommand, Result> {

  private final GLAccountRepository glAccountRepository;

  private final JournalEntryRepository journalEntryRepository;

  @Override
  public SingleResponse<Result> handler(CommonDeleteCommand cmd) {
    GLAccount glAccount = glAccountRepository.find(cmd.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.GL_ACCOUNT, cmd.getId()));
    Assert.isTrue(CollUtil.isEmpty(glAccount.getChildren()),
        "this account has children, please delete them first");

    Assert.isFalse(journalEntryRepository.existsByGlAccount(glAccount),
        "This GL Account cannot be deleted as it has transactions logged against it");

    return SingleResponse.of(
        Result.builder()
            .resourceId(glAccountRepository.delete(cmd.getId()))
            .build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.DELETE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.GL_ACCOUNT;
  }
}
