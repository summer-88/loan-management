package com.lipalater.loan.app.product.charge.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.product.charge.command.UpdateChargeProductCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.domain.loan.product.repository.ChargeProductRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.product.charge.PutChargeProductRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CHARGE_PRODUCT, action = ActionName.UPDATE)
public class UpdateChargeProductCommandHandler implements
    CommandSourceHandler<UpdateChargeProductCommand, Result> {

  private final ChargeProductRepository chargeProductRepository;

  @Override
  public SingleResponse<Result> processCommand(UpdateChargeProductCommand cmd) {
    ChargeProduct chargeProduct = chargeProductRepository.find(cmd.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CHARGE_PRODUCT, cmd.getId()));
    PutChargeProductRequest putChargeProductRequest = cmd.getPutChargeProductRequest();
    chargeProduct.updateChargeProduct(putChargeProductRequest);
    chargeProductRepository.save(chargeProduct);
    return SingleResponse.of(Result.builder().resourceId(chargeProduct.getId()).build());
  }


}
