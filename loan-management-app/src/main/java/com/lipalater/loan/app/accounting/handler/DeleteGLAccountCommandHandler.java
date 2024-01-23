package com.lipalater.loan.app.accounting.handler;

import cn.hutool.core.collection.CollUtil;
import com.lipalater.loan.app.accounting.command.DeleteGLAccountCommand;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.domain.accounting.repository.ProductToGLAccountMappingRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.GL_ACCOUNT, action = ActionName.DELETE)
public class DeleteGLAccountCommandHandler implements
    CommandSourceHandler<DeleteGLAccountCommand, Result> {

  private final GLAccountRepository glAccountRepository;

  private final JournalEntryRepository journalEntryRepository;

  private final ProductToGLAccountMappingRepository productToGLAccountMappingRepository;

  @Override
  public SingleResponse<Result> processCommand(DeleteGLAccountCommand command) {
    GLAccount glAccount = glAccountRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.GL_ACCOUNT, command.getId()));
    Assert.isTrue(CollUtil.isEmpty(glAccount.getChildren()),
        "this account has children, please delete them first");

    Assert.isFalse(journalEntryRepository.existsByGlAccount(glAccount),
        "This GL Account cannot be deleted as it has transactions logged against it");

    Assert.isTrue(CollUtil.isEmpty(productToGLAccountMappingRepository.findByGlAccountId(
            glAccount.getId())),
        "This GL Account cannot be deleted as it has been mapped to a product");

    return SingleResponse.of(
        Result.builder()
            .resourceId(glAccountRepository.delete(command.getId()))
            .build());
  }
}
