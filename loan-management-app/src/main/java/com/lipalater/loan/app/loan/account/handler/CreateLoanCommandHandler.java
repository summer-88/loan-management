package com.lipalater.loan.app.loan.account.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.account.command.CreateLoanCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.product.repository.LoanProductRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.account.PostLoansRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN, action = ActionName.CREATE)
public class CreateLoanCommandHandler implements CommandSourceHandler<CreateLoanCommand, Result> {

  private final LoanProductRepository loanProductRepository;

  @Override
  public SingleResponse<Result> processCommand(CreateLoanCommand command) {
    PostLoansRequest postLoansRequest = command.getPostLoansRequest();
    LoanProduct loanProduct = loanProductRepository.find(postLoansRequest.getProductId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN_PRODUCT,
            postLoansRequest.getProductId()));

    return null;
  }
}
