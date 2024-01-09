package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.organization.user.PutUserChangePasswordRequest;
import com.lipalater.loan.dto.shared.Command;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChangeUserPasswordCommand extends Command {

  @Serial
  private static final long serialVersionUID = 7841983795234109620L;

  private final PutUserChangePasswordRequest putUserChangePasswordRequest;

  public ChangeUserPasswordCommand(PutUserChangePasswordRequest putUserChangePasswordRequest) {
    this.putUserChangePasswordRequest = putUserChangePasswordRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.USER;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.CHANGE_PASSWORD;
  }
}
