package com.lipalater.loan.app.system.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.system.codevalue.PostCodeValueRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCodeValueCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = -1343693223780868020L;

  private final PostCodeValueRequest postCodeValueRequest;

  public CreateCodeValueCommand(PostCodeValueRequest postCodeValueRequest) {
    this.postCodeValueRequest = postCodeValueRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CODE_VALUE;
  }
}
