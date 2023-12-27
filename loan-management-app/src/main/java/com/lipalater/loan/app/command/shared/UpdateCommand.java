package com.lipalater.loan.app.command.shared;

import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.shared.Command;
import java.io.Serial;
import lombok.Getter;

@Getter
public abstract class UpdateCommand extends Command {

  @Serial
  private static final long serialVersionUID = -2005231028882197995L;

  private final Long id;

  protected UpdateCommand(Long id) {
    super();
    this.id = id;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.UPDATE;
  }
}
