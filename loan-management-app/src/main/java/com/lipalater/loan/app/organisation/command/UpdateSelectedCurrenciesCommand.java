package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.organization.currency.PutCurrenciesRequest;
import com.lipalater.loan.dto.shared.Command;
import java.io.Serial;
import lombok.Getter;

@Getter
public class UpdateSelectedCurrenciesCommand extends Command {

  @Serial
  private static final long serialVersionUID = 295051549005175151L;

  private final PutCurrenciesRequest putCurrenciesRequest;

  public UpdateSelectedCurrenciesCommand(PutCurrenciesRequest putCurrenciesRequest) {
    this.putCurrenciesRequest = putCurrenciesRequest;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.UPDATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CURRENCY;
  }
}
