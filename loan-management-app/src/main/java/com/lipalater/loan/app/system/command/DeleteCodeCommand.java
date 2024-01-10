package com.lipalater.loan.app.system.command;

import com.lipalater.loan.app.command.shared.DeleteCommand;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeleteCodeCommand extends DeleteCommand {

  @Serial
  private static final long serialVersionUID = -3587841664370231262L;

  public DeleteCodeCommand(Long id) {
    super(id);
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CODE;
  }
}
