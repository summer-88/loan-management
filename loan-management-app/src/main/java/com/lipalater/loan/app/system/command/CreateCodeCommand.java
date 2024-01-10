package com.lipalater.loan.app.system.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.system.code.PostCodeRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCodeCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = 2597681071862363094L;

  private final PostCodeRequest postCodeRequest;

  public CreateCodeCommand(PostCodeRequest postCodeRequest) {
    this.postCodeRequest = postCodeRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CODE;
  }
}
