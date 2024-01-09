package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.organization.user.PostUserRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateUserCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = 1604940953236192634L;

  private final PostUserRequest postUserRequest;

  public CreateUserCommand(PostUserRequest postUserRequest) {
    this.postUserRequest = postUserRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.USER;
  }
}

