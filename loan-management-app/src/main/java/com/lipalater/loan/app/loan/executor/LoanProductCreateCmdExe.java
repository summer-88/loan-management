package com.lipalater.loan.app.loan.executor;

import static org.springframework.util.CollectionUtils.isEmpty;

import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.app.loan.command.LoanProductCreateCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.comp.AprCalculator;
import com.lipalater.loan.domain.loan.model.FloatingRate;
import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.domain.loan.model.LoanChargeProduct;
import com.lipalater.loan.domain.loan.model.LoanProduct;
import com.lipalater.loan.domain.loan.model.Rate;
import com.lipalater.loan.domain.loan.repository.FloatingRateRepository;
import com.lipalater.loan.domain.loan.repository.FundRepository;
import com.lipalater.loan.domain.loan.repository.LoanChargeProductRepository;
import com.lipalater.loan.domain.loan.repository.LoanProductRepository;
import com.lipalater.loan.domain.loan.repository.RateRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.product.PostLoanProductsRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class LoanProductCreateCmdExe extends
    SynchronousCommandExecutor<LoanProductCreateCommand, Result> {

  private final FundRepository fundRepository;

  private final LoanChargeProductRepository loanChargeProductRepository;

  private final RateRepository rateRepository;

  private final FloatingRateRepository floatingRateRepository;

  private final AprCalculator aprCalculator;

  private final LoanProductRepository loanProductRepository;

  @Override
  public SingleResponse<Result> handler(LoanProductCreateCommand cmd) {
    PostLoanProductsRequest postLoanProductsRequest = cmd.getPostLoanProductsRequest();
    Fund fund = findFundByIdIfProvided(postLoanProductsRequest.getFundId());
    List<LoanChargeProduct> loanChargeProducts = assembleListOfProductCharges(
        postLoanProductsRequest.getCharges());
    List<Rate> rates = assembleListOfProductRates(postLoanProductsRequest.getRates());
    FloatingRate floatingRate = findFloatingRateByIdIfProvided(postLoanProductsRequest.getFloatingRatesId());
    LoanProduct loanProduct = LoanProduct.assembleFromJson(fund, loanChargeProducts,
        postLoanProductsRequest, aprCalculator, floatingRate, rates);
    loanProduct.updateLoanProductInRelatedClasses();
    loanProduct = loanProductRepository.save(loanProduct);

    return null;
  }

  private FloatingRate findFloatingRateByIdIfProvided(final Long floatingRatesId) {
    FloatingRate floatingRate = null;
    if (floatingRatesId != null) {
      floatingRate = this.floatingRateRepository.find(floatingRatesId)
          .orElseThrow(() -> ExceptionFactory.notFound("FloatingRate", floatingRatesId));
    }
    return floatingRate;
  }

  private Fund findFundByIdIfProvided(final Long fundId) {
    Fund fund = null;
    if (fundId != null) {
      fund = this.fundRepository.find(fundId)
          .orElseThrow(() -> ExceptionFactory.notFound("Fund", fundId));
    }
    return fund;
  }

  private List<LoanChargeProduct> assembleListOfProductCharges(List<Long> chargeIds) {
    if (isEmpty(chargeIds)) {
      return Collections.emptyList();
    }
    List<LoanChargeProduct> loanChargeProducts = new ArrayList<>(chargeIds.size());
    for (Long chargeId : chargeIds) {
      LoanChargeProduct loanChargeProduct = loanChargeProductRepository.find(chargeId)
          .orElseThrow(() -> ExceptionFactory.notFound("LoanChargeProduct", chargeId));
      loanChargeProducts.add(loanChargeProduct);
    }
    return loanChargeProducts;
  }


  private List<Rate> assembleListOfProductRates(List<Long> rateIds) {
    if (isEmpty(rateIds)) {
      return Collections.emptyList();
    }

    List<Rate> rates = new ArrayList<>(rateIds.size());
    for (Long rateId : rateIds) {
      Rate rate = this.rateRepository.find(rateId)
          .orElseThrow(() -> ExceptionFactory.notFound("Rate", rateId));
      rates.add(rate);
    }

    return rates;


  }

  @Override
  public ActionName getActionName() {
    return ActionName.CREATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN_PRODUCT;
  }
}
