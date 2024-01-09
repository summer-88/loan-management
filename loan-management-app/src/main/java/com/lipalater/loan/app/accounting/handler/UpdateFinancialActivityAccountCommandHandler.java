package com.lipalater.loan.app.accounting.handler;

import com.lipalater.loan.app.accounting.command.UpdateFinancialActivityAccountCommand;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.model.FinancialActivityAccount;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.accounting.repository.FinancialActivityAccountRepository;
import com.lipalater.loan.domain.accounting.repository.GLAccountRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.accounting.enums.FinancialActivityType;
import com.lipalater.loan.dto.accounting.financial.PutFinancialActivityAccountRequest;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.FinancialActivityAccountMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.FINANCIAL_ACTIVITY_ACCOUNT, action = ActionName.UPDATE)
public class UpdateFinancialActivityAccountCommandHandler implements
    CommandSourceHandler<UpdateFinancialActivityAccountCommand, Result> {

  private final GLAccountRepository glAccountRepository;

  private final FinancialActivityAccountRepository financialActivityAccountRepository;

  private final FinancialActivityAccountMapper financialActivityAccountMapper;

  @Override
  public SingleResponse<Result> processCommand(UpdateFinancialActivityAccountCommand command) {
    PutFinancialActivityAccountRequest putFinancialActivityAccountRequest = command.getPutFinancialActivityAccountRequest();
    GLAccount glAccount = glAccountRepository.find(
            putFinancialActivityAccountRequest.getGlAccountId())
        .orElseThrow(() -> ExceptionFactory
            .notFound(EntityName.GL_ACCOUNT, putFinancialActivityAccountRequest.getGlAccountId()));
    Assert.isTrue(glAccount.getType().equals(
            FinancialActivityType.financialActivityTypeAccountTypeMap.get(
                putFinancialActivityAccountRequest.getFinancialActivityType())),
        "Financial Activity " + putFinancialActivityAccountRequest.getFinancialActivityType().name()
            + " can only be associated with a Ledger Account of Type "
            + FinancialActivityType.financialActivityTypeAccountTypeMap.get(
            putFinancialActivityAccountRequest.getFinancialActivityType()).name());

    FinancialActivityAccount financialActivityAccount = financialActivityAccountRepository.findFirstByGlAccountIdAndFinancialActivityType(
        putFinancialActivityAccountRequest.getGlAccountId(),
        putFinancialActivityAccountRequest.getFinancialActivityType());

    FinancialActivityAccount exist = financialActivityAccountRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory
            .notFound(EntityName.FINANCIAL_ACTIVITY_ACCOUNT,
                putFinancialActivityAccountRequest.getGlAccountId()));
    Assert.isTrue(financialActivityAccount == null || financialActivityAccount.getId()
            .equals(exist.getId()),
        "Financial activity account already exists");

    FinancialActivityAccount domain = financialActivityAccountMapper.putRequestToDomain(
        putFinancialActivityAccountRequest);
    domain.setId(command.getId());

    return SingleResponse.of(
        Result.builder()
            .resourceId(financialActivityAccountRepository.save(
                domain).getId())
            .build());
  }
}
