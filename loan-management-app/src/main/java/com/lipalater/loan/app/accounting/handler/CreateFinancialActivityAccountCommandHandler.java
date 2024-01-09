package com.lipalater.loan.app.accounting.handler;

import com.lipalater.loan.app.accounting.command.CreateFinancialActivityAccountCommand;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.model.FinancialActivityAccount;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.repository.FinancialActivityAccountRepository;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import com.lipalater.loan.dto.accounting.financial.PostFinancialActivityAccountRequest;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.FinancialActivityAccountMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.FINANCIAL_ACTIVITY_ACCOUNT, action = ActionName.CREATE)
public class CreateFinancialActivityAccountCommandHandler implements
    CommandSourceHandler<CreateFinancialActivityAccountCommand, Result> {

  private final GLAccountRepository glAccountRepository;

  private final FinancialActivityAccountRepository financialActivityAccountRepository;

  private final FinancialActivityAccountMapper financialActivityAccountMapper;

  @Override
  public SingleResponse<Result> processCommand(CreateFinancialActivityAccountCommand command) {
    PostFinancialActivityAccountRequest postFinancialActivityAccountRequest = command.getPostFinancialActivityAccountRequest();
    GLAccount glAccount = glAccountRepository.find(
            postFinancialActivityAccountRequest.getGlAccountId())
        .orElseThrow(() -> ExceptionFactory
            .notFound(EntityName.GL_ACCOUNT, postFinancialActivityAccountRequest.getGlAccountId()));
    Assert.isTrue(glAccount.getType().equals(
            FinancialActivityType.financialActivityTypeAccountTypeMap.get(
                postFinancialActivityAccountRequest.getFinancialActivityType())),
        "Financial Activity " + postFinancialActivityAccountRequest.getFinancialActivityType()
            .name()
            + " can only be associated with a Ledger Account of Type "
            + FinancialActivityType.financialActivityTypeAccountTypeMap.get(
            postFinancialActivityAccountRequest.getFinancialActivityType()).name());

    FinancialActivityAccount financialActivityAccount = financialActivityAccountRepository.findFirstByGlAccountIdAndFinancialActivityType(
        postFinancialActivityAccountRequest.getGlAccountId(),
        postFinancialActivityAccountRequest.getFinancialActivityType());

    Assert.isTrue(financialActivityAccount == null, "Financial activity account already exists");

    return SingleResponse.of(
        Result.builder()
            .resourceId(financialActivityAccountRepository.save(
                financialActivityAccountMapper.postRequestToDomain(
                    postFinancialActivityAccountRequest)).getId())
            .build());
  }
}
