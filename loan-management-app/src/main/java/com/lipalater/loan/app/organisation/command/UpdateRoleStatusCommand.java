package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.organization.role.PutRoleStatusRequest;
import com.lipalater.loan.dto.shared.Command;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateRoleStatusCommand extends Command {

  @Serial
  private static final long serialVersionUID = 6811228544498000700L;

  private final PutRoleStatusRequest putRoleStatusRequest;

  private Long id;

  public UpdateRoleStatusCommand(Long id, PutRoleStatusRequest putRoleStatusRequest) {
    this.id = id;
    this.putRoleStatusRequest = putRoleStatusRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.ROLE;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.UPDATE_STATUS;
  }
}

