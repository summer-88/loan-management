package com.lipalater.loan.app.accounting.handler;

import static com.lipalater.loan.domain.accounting.constant.AccountingConstants.ASSET_TAG_OPTION_CODE_NAME;
import static com.lipalater.loan.domain.accounting.constant.AccountingConstants.EQUITY_TAG_OPTION_CODE_NAME;
import static com.lipalater.loan.domain.accounting.constant.AccountingConstants.EXPENSES_TAG_OPTION_CODE_NAME;
import static com.lipalater.loan.domain.accounting.constant.AccountingConstants.INCOME_TAG_OPTION_CODE_NAME;
import static com.lipalater.loan.domain.accounting.constant.AccountingConstants.LIABILITIES_TAG_OPTION_CODE_NAME;

import cn.hutool.core.collection.CollUtil;
import com.lipalater.loan.app.accounting.command.CreateGLAccountCommand;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.system.repository.CodeValueRepository;
import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.GLAccountUsage;
import com.lipalater.loan.dto.accounting.glaccount.PostGLAccountRequest;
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
@CommandType(entity = EntityName.GL_ACCOUNT, action = ActionName.CREATE)
public class CreateGLAccountCommandHandler implements
    CommandSourceHandler<CreateGLAccountCommand, Result> {

  private final GLAccountRepository glAccountRepository;
  private final GLAccountMapper glAccountMapper;
  private final CodeValueRepository codeValueRepository;

  @Override
  public SingleResponse<Result> processCommand(CreateGLAccountCommand command) {
    PostGLAccountRequest postGLAccountRequest = command.getPostGLAccountRequest();

    List<GLAccount> glAccounts = glAccountRepository.findByGlCodeOrNameIgnoreCase(
        postGLAccountRequest.getGlCode(),
        postGLAccountRequest.getName());
    Assert.isTrue(CollUtil.isEmpty(glAccounts), "GL account already exists");

    if (postGLAccountRequest.getParentId() != null) {
      GLAccount parent = glAccountRepository.find(postGLAccountRequest.getParentId())
          .orElseThrow(() -> new NotFoundException("parent id not found"));
      Assert.isTrue(parent.getUsage().equals(GLAccountUsage.HEADER),
          "Parent GL account usage must be a header account");
    }

    if (postGLAccountRequest.getTagId() != null) {
      String codeName = getCodeName(postGLAccountRequest.getType());
      CodeValue codeValue = codeValueRepository.findByCodeNameAndId(codeName,
          postGLAccountRequest.getTagId());
      Assert.isTrue(codeValue != null,
          "Code value with identifier " + postGLAccountRequest.getTagId()
              + " does not exist for a code with name "
              + codeName);
    }

    return SingleResponse.of(
        Result.builder()
            .resourceId(
                glAccountRepository.save(glAccountMapper.postRequestToDomain(postGLAccountRequest))
                    .getId())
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
