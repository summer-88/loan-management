package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.organization.role.PutRoleRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateRoleCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = 6866919945018377404L;

  private final PutRoleRequest putRoleRequest;

  public UpdateRoleCommand(Long id, PutRoleRequest putRoleRequest) {
    super(id);
    this.putRoleRequest = putRoleRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.ROLE;
  }
}
