package com.lipalater.loan.app.system.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.system.code.PutCodeRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCodeCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = 5334795821541240264L;

  private final PutCodeRequest putCodeRequest;

  public UpdateCodeCommand(Long id, PutCodeRequest putCodeRequest) {
    super(id);
    this.putCodeRequest = putCodeRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CODE;
  }
}
