package com.lipalater.loan.app.product.charge.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.product.charge.command.CreateChargeProductCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.domain.loan.product.repository.LoanChargeProductRepository;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.charge.PostChargeProductRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CHARGE_PRODUCT, action = ActionName.CREATE)
public class CreateChargeProductCommandHandler implements
    CommandSourceHandler<CreateChargeProductCommand, Result> {

  private final LoanChargeProductRepository loanChargeProductRepository;

  private final CurrencyRepository currencyRepository;

  @Override
  public SingleResponse<Result> processCommand(CreateChargeProductCommand cmd) {
    PostChargeProductRequest postChargeProductRequest = cmd.getPostChargeProductRequest();
    String currencyCode = postChargeProductRequest.getCurrencyCode();
    Currency currency = currencyRepository.findByCode(currencyCode)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CURRENCY, currencyCode));
    ChargeProduct chargeProduct = ChargeProduct.loanChargeProduct(
        postChargeProductRequest.getName(),
        postChargeProductRequest.getAmount(), currency.getCode(),
        postChargeProductRequest.getChargeAppliesTo(), postChargeProductRequest.getChargeTimeType(),
        postChargeProductRequest.getChargeCalculationType(),
        postChargeProductRequest.getChargePaymentMode(), postChargeProductRequest.isActive(),
        postChargeProductRequest.isPenalty(), false);
    chargeProduct = loanChargeProductRepository.save(chargeProduct);
    return SingleResponse.of(Result.builder().resourceId(chargeProduct.getId()).build());
  }


}
