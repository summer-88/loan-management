package com.lipalater.loan.app.accounting.executor;

import cn.hutool.core.collection.CollUtil;
import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.dto.accounting.enums.AccountUsage;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountSaveCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.GLAccountMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GLAccountSaveCmdExe extends SynchronousCommandExecutor<GLAccountSaveCommand, Result> {

  private final GLAccountRepository glAccountRepository;

  private final GLAccountMapper glAccountMapper;

  private final JournalEntryRepository journalEntryRepository;

  @Override
  public SingleResponse<Result> handler(GLAccountSaveCommand cmd) {
    List<GLAccount> glAccounts = glAccountRepository.findByGlCodeOrNameIgnoreCase(cmd.getGlCode(),
        cmd.getName());

    if (cmd.getId() == null) {
      Assert.isTrue(CollUtil.isEmpty(glAccounts), "GL account already exists");
    } else {
      GLAccount exist = glAccountRepository.find(cmd.getId())
          .orElseThrow(() -> new NotFoundException("id not found"));
      Assert.isTrue(
          CollUtil.isEmpty(glAccounts) || glAccounts.size() == 1 && glAccounts.getFirst().getId()
              .equals(exist.getId()),
          "GL account already exists");

      if (exist.getUsage().equals(AccountUsage.DETAIL) && cmd.getUsage()
          .equals(AccountUsage.HEADER)) {
        Assert.isFalse(journalEntryRepository.existsByGlAccount(exist),
            "This Usage of this (detail) GL Account as it already has transactions logged against it");
      }
    }

    if (cmd.getParentId() != null) {
      GLAccount parent = glAccountRepository.find(cmd.getParentId())
          .orElseThrow(() -> new NotFoundException("parent id not found"));
      Assert.isTrue(parent.getUsage().equals(AccountUsage.HEADER),
          "Parent GL account usage must be a header account");
    }

    return SingleResponse.of(
        Result.builder()
            .resourceId(glAccountRepository.save(glAccountMapper.cmdToDomain(cmd)).getId())
            .build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.CREATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.GL_ACCOUNT;
  }
}
