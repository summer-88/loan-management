package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.app.CommandExecutor;
import com.lipalater.loan.app.loan.command.LoanChargeProductCreateCommand;
import com.lipalater.loan.domain.loan.model.LoanChargeProduct;
import com.lipalater.loan.domain.loan.repository.LoanChargeProductRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class LoanChargeProductCreateCmdExe extends CommandExecutor<LoanChargeProductCreateCommand, Result> {

  private final LoanChargeProductRepository loanChargeProductRepository;

  @Override
  protected SingleResponse<Result> handler(LoanChargeProductCreateCommand cmd) {
    LoanChargeProduct loanChargeProduct = LoanChargeProduct.builder()
        .name(cmd.getName())
        .amount(cmd.getAmount())
        .currencyCode(cmd.getCurrencyCode())
        .chargeAppliesTo(cmd.getChargeAppliesTo())
        .chargeTimeType(cmd.getChargeTimeType())
        .chargeCalculationType(cmd.getChargeCalculationType())
        .chargePaymentMode(cmd.getChargePaymentMode())
        .active(cmd.isActive())
        .penalty(cmd.isPenalty())
        .build();
    loanChargeProduct = loanChargeProductRepository.save(loanChargeProduct);
    return SingleResponse.of(Result.builder().resourceId(loanChargeProduct.getId()).build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.CREATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN_CHARGE_PRODUCT;
  }

}
