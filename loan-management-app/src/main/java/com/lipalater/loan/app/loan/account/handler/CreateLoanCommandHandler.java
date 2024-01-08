package com.lipalater.loan.app.loan.account.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.account.command.CreateLoanCommand;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.customer.repository.CustomerRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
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

  private final CustomerRepository customerRepository;

  private final LoanRepository loanRepository;

  @Override
  public SingleResponse<Result> processCommand(CreateLoanCommand command) {
    PostLoansRequest postLoansRequest = command.getPostLoansRequest();
    LoanProduct loanProduct = loanProductRepository.find(postLoansRequest.getProductId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN_PRODUCT,
            postLoansRequest.getProductId()));
    Customer customer = customerRepository.find(postLoansRequest.getClientId())
        .orElseThrow(
            () -> ExceptionFactory.notFound(EntityName.CUSTOMER, postLoansRequest.getClientId()));
    loanRepository.findByExternalId(postLoansRequest.getExternalId())
        .ifPresent(loan -> ExceptionFactory.conflict(EntityName.LOAN, loan.getExternalId()));
    if (postLoansRequest.getFixedPrincipalPercentagePerInstallment() != null
        && postLoansRequest.getAmortizationType().isEqualPrincipal()) {

    }

    return null;
  }
}
