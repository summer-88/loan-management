package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.Command;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResetUserPasswordCommand extends Command {

  @Serial
  private static final long serialVersionUID = 5234109506354622612L;

  private final Long id;

  private final String password;

  public ResetUserPasswordCommand(Long id, String password) {
    this.id = id;
    this.password = password;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.USER;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.RESET_PASSWORD;
  }
}
