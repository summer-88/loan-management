package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.organization.role.PostRolePermissionRequest;
import com.lipalater.loan.dto.shared.Command;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateRolePermissionCommand extends Command {

  @Serial
  private static final long serialVersionUID = 3576886508131587474L;

  private final Long id;

  private final PostRolePermissionRequest postRolePermissionRequest;

  public CreateRolePermissionCommand(Long id, PostRolePermissionRequest postRolePermissionRequest) {
    this.id = id;
    this.postRolePermissionRequest = postRolePermissionRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.ROLE;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.SET_PERMISSIONS;
  }
}
