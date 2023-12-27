package com.lipalater.loan.app.command.shared;

import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.shared.Command;
import java.io.Serial;

public abstract class CreateCommand extends Command {

  @Serial
  private static final long serialVersionUID = -2005231028882197995L;

  @Override
  public ActionName getActionName() {
    return ActionName.CREATE;
  }
}
