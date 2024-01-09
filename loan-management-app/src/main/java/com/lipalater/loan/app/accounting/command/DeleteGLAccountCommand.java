package com.lipalater.loan.app.accounting.command;

import com.lipalater.loan.app.command.shared.DeleteCommand;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeleteGLAccountCommand extends DeleteCommand {

  @Serial
  private static final long serialVersionUID = -299166443142340137L;

  public DeleteGLAccountCommand(Long id) {
    super(id);
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.GL_ACCOUNT;
  }
}
