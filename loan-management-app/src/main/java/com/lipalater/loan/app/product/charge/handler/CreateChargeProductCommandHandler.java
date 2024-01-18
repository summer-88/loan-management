package com.lipalater.loan.app.product.charge.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.product.charge.command.CreateChargeProductCommand;
import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.domain.loan.product.repository.ChargeProductRepository;
import com.lipalater.loan.domain.loan.service.FindDomainService;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.tax.entity.TaxGroup;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.product.charge.PostChargeProductRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CHARGE_PRODUCT, action = ActionName.CREATE)
public class CreateChargeProductCommandHandler implements
    CommandSourceHandler<CreateChargeProductCommand, Result> {

  private final ChargeProductRepository chargeProductRepository;

  private final FindDomainService findDomainService;

  @Override
  public SingleResponse<Result> processCommand(CreateChargeProductCommand cmd) {
    PostChargeProductRequest postChargeProductRequest = cmd.getPostChargeProductRequest();
    String currencyCode = postChargeProductRequest.getCurrencyCode();
    findDomainService.findCurrencyByCodeIfProvided(currencyCode);
    GLAccount glAccount = findDomainService.findGLAccountByIdIfProvided(
        postChargeProductRequest.getIncomeAccountId());
    TaxGroup taxGroup = null;
    PaymentType paymentType = null;
    if (postChargeProductRequest.isEnablePaymentType()) {
      paymentType = findDomainService.findPaymentTypeByIdIfProvided(
          postChargeProductRequest.getPaymentTypeId());
    }
    ChargeProduct chargeProduct = ChargeProduct.create(postChargeProductRequest, glAccount,
        taxGroup, paymentType);
    chargeProduct = chargeProductRepository.save(chargeProduct);
    return SingleResponse.of(Result.builder().resourceId(chargeProduct.getId()).build());
  }


}
