package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.app.CommandExecutor;
import com.lipalater.loan.app.loan.command.LoanChargeProductCreateCommand;
import com.lipalater.loan.app.loan.event.LoanChargeProductCreateEvent;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.product.LoanChargeProductDto;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class LoanChargeProductCreateCmdExe extends CommandExecutor<LoanChargeProductCreateCommand, LoanChargeProductDto> {

  private final ApplicationContext applicationContext;

  @Override
  protected SingleResponse<LoanChargeProductDto> handler(LoanChargeProductCreateCommand cmd) {
    return null;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.CREATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN_CHARGE_PRODUCT;
  }

  @Override
  public void pushErrorEvent(LoanChargeProductCreateCommand cmd) {
    applicationContext.publishEvent(new LoanChargeProductCreateEvent(cmd));
  }

  @Override
  public void pushSuccessEvent(LoanChargeProductCreateCommand cmd) {
    applicationContext.publishEvent(new LoanChargeProductCreateEvent(cmd));
  }

  @Override
  public void pushFailedEvent(LoanChargeProductCreateCommand cmd) {
    applicationContext.publishEvent(new LoanChargeProductCreateEvent(cmd));
  }
}
