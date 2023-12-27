package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.app.loan.command.LoanChargeProductCreateCommand;
import com.lipalater.loan.domain.loan.model.LoanChargeProduct;
import com.lipalater.loan.domain.loan.repository.LoanChargeProductRepository;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class LoanChargeProductCreateCmdExe extends
    SynchronousCommandExecutor<LoanChargeProductCreateCommand, Result> {

  private final LoanChargeProductRepository loanChargeProductRepository;

  @Override
  public SingleResponse<Result> handler(LoanChargeProductCreateCommand cmd) {
    String currencyCode = cmd.getCurrencyCode();
    Currency currency = super.getCurrency(currencyCode);
    LoanChargeProduct loanChargeProduct = LoanChargeProduct.loanChargeProduct(cmd.getName(),
        cmd.getAmount(), currency, cmd.getChargeAppliesTo(), cmd.getChargeTimeType(),
        cmd.getChargeCalculationType(),
        cmd.getChargePaymentMode(), cmd.isActive(), cmd.isPenalty(), false);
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
