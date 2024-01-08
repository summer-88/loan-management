package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.organization.office.PostOfficeRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOfficeCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = 3576886508131587474L;

  private final PostOfficeRequest postOfficeRequest;

  public CreateOfficeCommand(PostOfficeRequest postOfficeRequest) {
    this.postOfficeRequest = postOfficeRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.OFFICE;
  }
}
