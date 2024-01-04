package com.lipalater.loan.app.accounting.executor;

import cn.hutool.core.collection.CollUtil;
import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.system.repository.CodeValueRepository;
import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.GLAccountUsage;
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

  public static final String ASSET_TAG_OPTION_CODE_NAME = "AssetAccountTags";
  public static final String LIABILITIES_TAG_OPTION_CODE_NAME = "LiabilityAccountTags";
  public static final String EQUITY_TAG_OPTION_CODE_NAME = "EquityAccountTags";
  public static final String INCOME_TAG_OPTION_CODE_NAME = "IncomeAccountTags";
  public static final String EXPENSES_TAG_OPTION_CODE_NAME = "ExpenseAccountTags";
  private final GLAccountRepository glAccountRepository;
  private final GLAccountMapper glAccountMapper;
  private final JournalEntryRepository journalEntryRepository;
  private final CodeValueRepository codeValueRepository;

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

      if (exist.getUsage().equals(GLAccountUsage.DETAIL) && cmd.getUsage()
          .equals(GLAccountUsage.HEADER)) {
        Assert.isFalse(journalEntryRepository.existsByGlAccount(exist),
            "This Usage of this (detail) GL Account as it already has transactions logged against it");
      }
    }

    if (cmd.getParentId() != null) {
      GLAccount parent = glAccountRepository.find(cmd.getParentId())
          .orElseThrow(() -> new NotFoundException("parent id not found"));
      Assert.isTrue(parent.getUsage().equals(GLAccountUsage.HEADER),
          "Parent GL account usage must be a header account");
    }

    if (cmd.getTagId() != null) {
      String codeName = getCodeName(cmd.getType());
      CodeValue codeValue = codeValueRepository.findByCodeNameAndId(codeName, cmd.getTagId());
      Assert.isTrue(codeValue != null,
          "Code value with identifier " + cmd.getTagId() + " does not exist for a code with name "
              + codeName);
    }

    return SingleResponse.of(
        Result.builder()
            .resourceId(glAccountRepository.save(glAccountMapper.cmdToDomain(cmd)).getId())
            .build());
  }

  private String getCodeName(GLAccountType type) {
    return switch (type) {
      case ASSET -> ASSET_TAG_OPTION_CODE_NAME;
      case LIABILITY -> LIABILITIES_TAG_OPTION_CODE_NAME;
      case EQUITY -> EQUITY_TAG_OPTION_CODE_NAME;
      case INCOME -> INCOME_TAG_OPTION_CODE_NAME;
      case EXPENSE -> EXPENSES_TAG_OPTION_CODE_NAME;
    };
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
