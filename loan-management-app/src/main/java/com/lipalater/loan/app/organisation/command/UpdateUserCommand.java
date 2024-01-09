package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.organization.user.PutUserRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = -2716802512315882135L;

  private final PutUserRequest putUserRequest;

  public UpdateUserCommand(Long id, PutUserRequest putUserRequest) {
    super(id);
    this.putUserRequest = putUserRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.USER;
  }
}
