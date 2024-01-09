package com.lipalater.loan.app.accounting.handler;

import com.lipalater.loan.app.accounting.command.DeleteFinancialActivityAccountCommand;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.model.FinancialActivityAccount;
import com.lipalater.loan.domain.accounting.repository.FinancialActivityAccountRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.FINANCIAL_ACTIVITY_ACCOUNT, action = ActionName.DELETE)
public class DeleteFinancialActivityAccountCommandHandler implements
    CommandSourceHandler<DeleteFinancialActivityAccountCommand, Result> {

  private final FinancialActivityAccountRepository financialActivityAccountRepository;

  @Override
  public SingleResponse<Result> processCommand(DeleteFinancialActivityAccountCommand command) {
    FinancialActivityAccount financialActivityAccount = financialActivityAccountRepository.find(
            command.getId())
        .orElseThrow(
            () -> ExceptionFactory.notFound(EntityName.FINANCIAL_ACTIVITY_ACCOUNT,
                command.getId()));

    return SingleResponse.of(
        Result.builder()
            .resourceId(financialActivityAccountRepository.delete(financialActivityAccount.getId()))
            .build());
  }
}
