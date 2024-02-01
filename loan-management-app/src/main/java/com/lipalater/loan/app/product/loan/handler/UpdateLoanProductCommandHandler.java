package com.lipalater.loan.app.product.loan.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.product.loan.command.UpdateLoanProductCommand;
import com.lipalater.loan.app.product.loan.validator.LoanProductValidator;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.product.model.LoanProductMinMaxConstraints;
import com.lipalater.loan.domain.loan.product.repository.LoanProductRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.product.loan.PostLoanProductsRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN_PRODUCT, action = ActionName.UPDATE)
public class UpdateLoanProductCommandHandler implements
    CommandSourceHandler<UpdateLoanProductCommand, Result> {

  private final LoanProductValidator loanProductValidator;

  private final LoanProductRepository loanProductRepository;

  @Transactional
  @Override
  public SingleResponse<Result> processCommand(UpdateLoanProductCommand command) {
    PostLoanProductsRequest postLoanProductsRequest = command.getPostLoanProductsRequest();
    loanProductValidator.validateLoanProduct(postLoanProductsRequest);
    LoanProduct loanProduct = loanProductRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN_PRODUCT, command.getId()));
    LoanProductMinMaxConstraints loanProductMinMaxConstraints = loanProduct.loanProductMinMaxConstraints();
    loanProductMinMaxConstraints.setMinPrincipal(postLoanProductsRequest.getMinPrincipal());
    loanProductMinMaxConstraints.setMaxPrincipal(postLoanProductsRequest.getMaxPrincipal());
    loanProductMinMaxConstraints.setMinNominalInterestRatePerPeriod(
        postLoanProductsRequest.getMinInterestRatePerPeriod());
    loanProductMinMaxConstraints.setMaxNominalInterestRatePerPeriod(
        postLoanProductsRequest.getMaxInterestRatePerPeriod());
    loanProductMinMaxConstraints.setMinNumberOfRepayments(
        postLoanProductsRequest.getMinNumberOfRepayments());
    loanProductMinMaxConstraints.setMaxNumberOfRepayments(
        postLoanProductsRequest.getMaxNumberOfRepayments());
    loanProduct.setLinkedToFloatingInterestRate(
        ObjectUtils.defaultIfNull(postLoanProductsRequest.getIsLinkedToFloatingInterestRates(),
            Boolean.FALSE));

    loanProduct.validateLoanProductPreSave();
    loanProductRepository.save(loanProduct);
    return SingleResponse.of(Result.builder().resourceId(loanProduct.getId()).build());
  }


}
