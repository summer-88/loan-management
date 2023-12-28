package com.lipalater.loan.app.loan.handler;

import static org.springframework.util.CollectionUtils.isEmpty;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.command.UpdateLoanProductCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.comp.AprCalculator;
import com.lipalater.loan.domain.loan.model.ChargeProduct;
import com.lipalater.loan.domain.loan.model.FloatingRate;
import com.lipalater.loan.domain.loan.model.Fund;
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
import com.lipalater.loan.dto.loan.product.PutLoanProductsRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN_PRODUCT, action = ActionName.CREATE)
public class UpdateLoanProductCommandHandler implements
    CommandSourceHandler<UpdateLoanProductCommand, Result> {

  private final FundRepository fundRepository;

  private final LoanChargeProductRepository loanChargeProductRepository;

  private final RateRepository rateRepository;

  private final FloatingRateRepository floatingRateRepository;

  private final AprCalculator aprCalculator;

  private final LoanProductRepository loanProductRepository;

  @Override
  public SingleResponse<Result> processCommand(UpdateLoanProductCommand command) {
    PutLoanProductsRequest putLoanProductsRequest = command.getPutLoanProductsRequest();
    LoanProduct loanProduct = loanProductRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN_PRODUCT, command.getId()));

    return SingleResponse.of(Result.builder().resourceId(loanProduct.getId()).build());
  }

  private FloatingRate findFloatingRateByIdIfProvided(final Long floatingRatesId) {
    FloatingRate floatingRate = null;
    if (floatingRatesId != null) {
      floatingRate = this.floatingRateRepository.find(floatingRatesId)
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.FLOATING_RATE, floatingRatesId));
    }
    return floatingRate;
  }

  private Fund findFundByIdIfProvided(final Long fundId) {
    Fund fund = null;
    if (fundId != null) {
      fund = this.fundRepository.find(fundId)
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.FUND, fundId));
    }
    return fund;
  }

  private List<ChargeProduct> assembleListOfProductCharges(List<Long> chargeIds) {
    if (isEmpty(chargeIds)) {
      return Collections.emptyList();
    }
    List<ChargeProduct> chargeProducts = new ArrayList<>(chargeIds.size());
    for (Long chargeId : chargeIds) {
      ChargeProduct chargeProduct = loanChargeProductRepository.find(chargeId)
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CHARGE_PRODUCT, chargeId));
      chargeProducts.add(chargeProduct);
    }
    return chargeProducts;
  }


  private List<Rate> assembleListOfProductRates(List<Long> rateIds) {
    if (isEmpty(rateIds)) {
      return Collections.emptyList();
    }

    List<Rate> rates = new ArrayList<>(rateIds.size());
    for (Long rateId : rateIds) {
      Rate rate = this.rateRepository.find(rateId)
          .orElseThrow(() -> ExceptionFactory.notFound(EntityName.RATE, rateId));
      rates.add(rate);
    }

    return rates;


  }

}
