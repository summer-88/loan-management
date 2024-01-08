package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.organization.office.PutOfficeRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateOfficeCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = 3576886508131587474L;

  private final PutOfficeRequest putOfficeRequest;

  public UpdateOfficeCommand(Long id, PutOfficeRequest putOfficeRequest) {
    super(id);
    this.putOfficeRequest = putOfficeRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.OFFICE;
  }
}
