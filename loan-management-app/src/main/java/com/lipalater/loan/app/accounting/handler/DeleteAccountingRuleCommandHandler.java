package com.lipalater.loan.app.accounting.handler;

import com.lipalater.loan.app.accounting.command.DeleteAccountingRuleCommand;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.model.AccountingRule;
import com.lipalater.loan.domain.accounting.repository.AccountingRuleRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.ACCOUNTING_RULE, action = ActionName.DELETE)
public class DeleteAccountingRuleCommandHandler implements
    CommandSourceHandler<DeleteAccountingRuleCommand, Result> {

  private final AccountingRuleRepository accountingRuleRepository;

  @Override
  public SingleResponse<Result> processCommand(DeleteAccountingRuleCommand command) {
    AccountingRule accountingRule = accountingRuleRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.ACCOUNTING_RULE, command.getId()));

    return SingleResponse.of(
        Result.builder()
            .resourceId(accountingRuleRepository.delete(accountingRule.getId()))
            .build());
  }
}
