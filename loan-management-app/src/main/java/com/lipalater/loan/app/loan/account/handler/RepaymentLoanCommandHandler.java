package com.lipalater.loan.app.loan.account.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.account.command.RepaymentLoanCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.model.DefaultLoanLifecycleStateMachine;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.domain.loan.comp.LoanRepaymentScheduleTransactionProcessorFactory;
import com.lipalater.loan.domain.loan.comp.LoanSummaryWrapper;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN, action = ActionName.REPAYMENT)
public class RepaymentLoanCommandHandler implements
    CommandSourceHandler<RepaymentLoanCommand, Result> {

  private final LoanRepository loanRepository;
  private final LoanSummaryWrapper loanSummaryWrapper;
  private final LoanRepaymentScheduleTransactionProcessorFactory loanRepaymentScheduleTransactionProcessorFactory;

  @Transactional
  @Override
  public SingleResponse<Result> processCommand(RepaymentLoanCommand command) {
    Long loanId = command.getId();
    Loan loan = loanRepository.find(loanId)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN, loanId));
    loan.setHelpers(new DefaultLoanLifecycleStateMachine(), this.loanSummaryWrapper,
        this.loanRepaymentScheduleTransactionProcessorFactory);

    return SingleResponse.of(Result.builder().resourceId(loanId).build());
  }
}
