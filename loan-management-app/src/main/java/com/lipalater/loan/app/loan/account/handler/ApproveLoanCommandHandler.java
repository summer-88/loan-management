package com.lipalater.loan.app.loan.account.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.account.command.ApproveLoanCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.domain.loan.comp.LoanSummaryWrapper;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.account.ApproveLoanRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN, action = ActionName.APPROVE)
public class ApproveLoanCommandHandler implements CommandSourceHandler<ApproveLoanCommand, Result> {

  private final LoanRepository loanRepository;

  private final LoanSummaryWrapper loanSummaryWrapper;

  @Transactional
  @Override
  public SingleResponse<Result> processCommand(ApproveLoanCommand command) {
    Long loanId = command.getId();
    Loan loan = loanRepository.find(loanId)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN, loanId));

    ApproveLoanRequest approveLoanRequest = command.getApproveLoanRequest();

    return SingleResponse.of(Result.builder().resourceId(loanId).build());
  }
}
