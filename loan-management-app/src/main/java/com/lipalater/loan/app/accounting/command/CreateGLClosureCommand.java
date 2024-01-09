package com.lipalater.loan.app.accounting.command;


import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.accounting.glclosure.PostGLClosureRequest;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateGLClosureCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = -4406360153688115985L;

  private final PostGLClosureRequest postGLClosureRequest;

  public CreateGLClosureCommand(PostGLClosureRequest postGLClosureRequest) {
    this.postGLClosureRequest = postGLClosureRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.GL_CLOSURE;
  }
}

