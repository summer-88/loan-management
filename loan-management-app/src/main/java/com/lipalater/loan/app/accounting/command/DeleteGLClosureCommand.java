package com.lipalater.loan.app.accounting.command;

import com.lipalater.loan.app.command.shared.DeleteCommand;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeleteGLClosureCommand extends DeleteCommand {

  @Serial
  private static final long serialVersionUID = 8944254090142770361L;

  public DeleteGLClosureCommand(Long id) {
    super(id);
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.GL_CLOSURE;
  }
}