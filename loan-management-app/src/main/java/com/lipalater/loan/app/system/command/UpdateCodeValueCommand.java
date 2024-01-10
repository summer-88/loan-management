package com.lipalater.loan.app.system.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.system.codevalue.PutCodeValueRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCodeValueCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = -1952204804567683835L;

  private final PutCodeValueRequest putCodeValueRequest;

  public UpdateCodeValueCommand(Long id, PutCodeValueRequest putCodeValueRequest) {
    super(id);
    this.putCodeValueRequest = putCodeValueRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CODE_VALUE;
  }
}
