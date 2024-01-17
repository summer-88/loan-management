package com.lipalater.loan.app.product.loan.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.product.loan.command.DeleteLoanProductCommand;
import com.lipalater.loan.domain.loan.product.repository.LoanProductRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN_PRODUCT, action = ActionName.DELETE)
public class DeleteLoanProductCommandHandler implements
    CommandSourceHandler<DeleteLoanProductCommand, Result> {

  private final LoanProductRepository loanProductRepository;

  @Transactional
  @Override
  public SingleResponse<Result> processCommand(DeleteLoanProductCommand command) {
    loanProductRepository.delete(command.getId());
    return SingleResponse.of(Result.builder().resourceId(command.getId()).build());
  }
}
