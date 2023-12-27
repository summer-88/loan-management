package com.lipalater.loan.app.loan.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.command.UpdateChargeProductCommand;
import com.lipalater.loan.domain.loan.model.ChargeProduct;
import com.lipalater.loan.domain.loan.repository.LoanChargeProductRepository;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CHARGE_PRODUCT, action = ActionName.UPDATE)
public class UpdateChargeProductCommandHandler implements
    CommandSourceHandler<UpdateChargeProductCommand, Result> {

  private final LoanChargeProductRepository loanChargeProductRepository;

  private final CurrencyRepository currencyRepository;

  @Override
  public SingleResponse<Result> processCommand(UpdateChargeProductCommand cmd) {
    ChargeProduct chargeProduct = loanChargeProductRepository.find(cmd.getId()).orElseThrow();
    return SingleResponse.of(Result.builder().resourceId(chargeProduct.getId()).build());
  }


}
