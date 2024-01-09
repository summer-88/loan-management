package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.organization.role.PostRoleRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateRoleCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = -8433466509546265821L;

  private final PostRoleRequest postRoleRequest;

  public CreateRoleCommand(PostRoleRequest postRoleRequest) {
    this.postRoleRequest = postRoleRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.ROLE;
  }
}
