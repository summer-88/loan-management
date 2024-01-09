package com.lipalater.loan.app.accounting.handler;

import static com.lipalater.loan.domain.accounting.constant.AccountingConstants.ASSET_TAG_OPTION_CODE_NAME;
import static com.lipalater.loan.domain.accounting.constant.AccountingConstants.EQUITY_TAG_OPTION_CODE_NAME;
import static com.lipalater.loan.domain.accounting.constant.AccountingConstants.EXPENSES_TAG_OPTION_CODE_NAME;
import static com.lipalater.loan.domain.accounting.constant.AccountingConstants.INCOME_TAG_OPTION_CODE_NAME;
import static com.lipalater.loan.domain.accounting.constant.AccountingConstants.LIABILITIES_TAG_OPTION_CODE_NAME;

import cn.hutool.core.collection.CollUtil;
import com.lipalater.loan.app.accounting.command.UpdateGLAccountCommand;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.system.repository.CodeValueRepository;
import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.GLAccountUsage;
import com.lipalater.loan.dto.accounting.glaccount.PutGLAccountRequest;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.GLAccountMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.GL_ACCOUNT, action = ActionName.UPDATE)
public class UpdateGLAccountCommandHandler implements
    CommandSourceHandler<UpdateGLAccountCommand, Result> {

  private final GLAccountRepository glAccountRepository;
  private final GLAccountMapper glAccountMapper;
  private final JournalEntryRepository journalEntryRepository;
  private final CodeValueRepository codeValueRepository;

  @Override
  public SingleResponse<Result> processCommand(UpdateGLAccountCommand command) {
    PutGLAccountRequest putGLAccountRequest = command.getPutGLAccountRequest();
    List<GLAccount> glAccounts = glAccountRepository.findByGlCodeOrNameIgnoreCase(
        putGLAccountRequest.getGlCode(),
        putGLAccountRequest.getName());

    GLAccount exist = glAccountRepository.find(command.getId())
        .orElseThrow(() -> new NotFoundException("id not found"));
    Assert.isTrue(
        CollUtil.isEmpty(glAccounts) || glAccounts.size() == 1 && glAccounts.getFirst().getId()
            .equals(exist.getId()),
        "GL account already exists");

    if (exist.getUsage().equals(GLAccountUsage.DETAIL) && putGLAccountRequest.getUsage()
        .equals(GLAccountUsage.HEADER)) {
      Assert.isFalse(journalEntryRepository.existsByGlAccount(exist),
          "This Usage of this (detail) GL Account as it already has transactions logged against it");
    }

    if (putGLAccountRequest.getParentId() != null) {
      GLAccount parent = glAccountRepository.find(putGLAccountRequest.getParentId())
          .orElseThrow(() -> new NotFoundException("parent id not found"));
      Assert.isTrue(parent.getUsage().equals(GLAccountUsage.HEADER),
          "Parent GL account usage must be a header account");
    }

    if (putGLAccountRequest.getTagId() != null) {
      String codeName = getCodeName(putGLAccountRequest.getType());
      CodeValue codeValue = codeValueRepository.findByCodeNameAndId(codeName,
          putGLAccountRequest.getTagId());
      Assert.isTrue(codeValue != null,
          "Code value with identifier " + putGLAccountRequest.getTagId()
              + " does not exist for a code with name "
              + codeName);
    }

    GLAccount domain = glAccountMapper.putRequestToDomain(putGLAccountRequest);
    domain.setId(command.getId());

    return SingleResponse.of(
        Result.builder()
            .resourceId(glAccountRepository.save(domain).getId())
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
}
