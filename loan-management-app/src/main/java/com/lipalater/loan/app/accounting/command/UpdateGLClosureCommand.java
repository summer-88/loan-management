package com.lipalater.loan.app.accounting.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.accounting.glclosure.PutGLClosureRequest;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateGLClosureCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = 3508670818613651442L;

  private final PutGLClosureRequest putGLClosureRequest;

  public UpdateGLClosureCommand(Long id, PutGLClosureRequest putGLClosureRequest) {
    super(id);
    this.putGLClosureRequest = putGLClosureRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.GL_CLOSURE;
  }
}
