package com.lipalater.loan.app.accounting.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.accounting.glaccount.PutGLAccountRequest;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateGLAccountCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = 9026896680957921472L;

  private final PutGLAccountRequest putGLAccountRequest;

  public UpdateGLAccountCommand(Long id, PutGLAccountRequest putGLAccountRequest) {
    super(id);
    this.putGLAccountRequest = putGLAccountRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.GL_ACCOUNT;
  }
}
