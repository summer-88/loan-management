package com.lipalater.loan.app.product.loan.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.product.loan.command.UpdateLoanProductCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.product.repository.LoanProductRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.product.loan.PutLoanProductsRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN_PRODUCT, action = ActionName.UPDATE)
public class UpdateLoanProductCommandHandler implements
    CommandSourceHandler<UpdateLoanProductCommand, Result> {

  private final LoanProductRepository loanProductRepository;

  @Transactional
  @Override
  public SingleResponse<Result> processCommand(UpdateLoanProductCommand command) {
    PutLoanProductsRequest putLoanProductsRequest = command.getPutLoanProductsRequest();
    LoanProduct loanProduct = loanProductRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN_PRODUCT, command.getId()));
    loanProduct.update(putLoanProductsRequest);
    loanProduct.validateLoanProductPreSave();
    loanProductRepository.save(loanProduct);
    return SingleResponse.of(Result.builder().resourceId(loanProduct.getId()).build());
  }

}
