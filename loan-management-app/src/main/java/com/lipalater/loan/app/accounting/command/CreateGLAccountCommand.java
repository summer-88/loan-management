package com.lipalater.loan.app.accounting.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.accounting.glaccount.PostGLAccountRequest;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateGLAccountCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = 9125538793671865927L;

  private final PostGLAccountRequest postGLAccountRequest;

  public CreateGLAccountCommand(PostGLAccountRequest postGLAccountRequest) {
    this.postGLAccountRequest = postGLAccountRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.GL_ACCOUNT;
  }
}
