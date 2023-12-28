package com.lipalater.loan.app.accounting.executor;

import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.accounting.model.FinancialActivityAccount;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.repository.FinancialActivityAccountRepository;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import com.lipalater.loan.dto.accounting.journal.FinancialActivityAccountSaveCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.FinancialActivityAccountMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FinancialActivityAccountSaveCmdExe extends
    SynchronousCommandExecutor<FinancialActivityAccountSaveCommand, Result> {

  private final GLAccountRepository glAccountRepository;

  private final FinancialActivityAccountRepository financialActivityAccountRepository;

  private final FinancialActivityAccountMapper financialActivityAccountMapper;

  @Override
  public SingleResponse<Result> handler(FinancialActivityAccountSaveCommand cmd) {
    GLAccount glAccount = glAccountRepository.find(cmd.getGlAccountId())
        .orElseThrow(() -> ExceptionFactory
            .notFound(EntityName.GL_ACCOUNT, cmd.getGlAccountId()));
    Assert.isTrue(glAccount.getType().equals(
            FinancialActivityType.financialActivityTypeAccountTypeMap.get(
                cmd.getFinancialActivityType())),
        "Financial Activity " + cmd.getFinancialActivityType().name()
            + " can only be associated with a Ledger Account of Type "
            + FinancialActivityType.financialActivityTypeAccountTypeMap.get(
            cmd.getFinancialActivityType()).name());

    FinancialActivityAccount financialActivityAccount = financialActivityAccountRepository.findFirstByGlAccountIdAndFinancialActivityType(
        cmd.getGlAccountId(), cmd.getFinancialActivityType());

    if (cmd.getId() == null) {
      Assert.isTrue(financialActivityAccount == null, "Financial activity account already exists");
    } else {
      FinancialActivityAccount exist = financialActivityAccountRepository.find(cmd.getId())
          .orElseThrow(() -> new NotFoundException("id not found"));
      Assert.isTrue(financialActivityAccount == null || financialActivityAccount.getId()
              .equals(exist.getId()),
          "Financial activity account already exists");
    }

    return SingleResponse.of(
        Result.builder()
            .resourceId(financialActivityAccountRepository.save(
                financialActivityAccountMapper.cmdToDomain(cmd)).getId())
            .build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.CREATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.FINANCIAL_ACTIVITY_ACCOUNT;
  }
}
