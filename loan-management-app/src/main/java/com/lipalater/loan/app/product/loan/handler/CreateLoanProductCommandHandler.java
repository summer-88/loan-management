package com.lipalater.loan.app.product.loan.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.product.loan.command.CreateLoanProductCommand;
import com.lipalater.loan.domain.loan.comp.AprCalculator;
import com.lipalater.loan.domain.loan.model.FloatingRate;
import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.domain.loan.model.Rate;
import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.product.repository.LoanProductRepository;
import com.lipalater.loan.domain.loan.service.FindDomainService;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.PostLoanProductsRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN_PRODUCT, action = ActionName.CREATE)
public class CreateLoanProductCommandHandler implements
    CommandSourceHandler<CreateLoanProductCommand, Result> {

  private final FindDomainService findDomainService;

  private final AprCalculator aprCalculator;

  private final LoanProductRepository loanProductRepository;

  @Override
  public SingleResponse<Result> processCommand(CreateLoanProductCommand command) {
    PostLoanProductsRequest postLoanProductsRequest = command.getPostLoanProductsRequest();
    Fund fund = findDomainService.findFundByIdIfProvided(postLoanProductsRequest.getFundId());
    List<ChargeProduct> chargeProducts = findDomainService.assembleListOfProductCharges(
        postLoanProductsRequest.getCharges());
    List<Rate> rates = findDomainService.assembleListOfProductRates(
        postLoanProductsRequest.getRates());
    FloatingRate floatingRate = findDomainService.findFloatingRateByIdIfProvided(
        postLoanProductsRequest.getFloatingRatesId());
    LoanProduct loanProduct = LoanProduct.assembleFromJson(fund, chargeProducts,
        postLoanProductsRequest, aprCalculator, floatingRate, rates);
    loanProduct.updateLoanProductInRelatedClasses();
    loanProduct = loanProductRepository.save(loanProduct);

    return SingleResponse.of(Result.builder().resourceId(loanProduct.getId()).build());
  }

}
