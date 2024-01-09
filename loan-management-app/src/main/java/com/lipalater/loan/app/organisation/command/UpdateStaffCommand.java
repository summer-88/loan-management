package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.organization.staff.PutStaffRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateStaffCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = 4205914315687136505L;

  private final PutStaffRequest putStaffRequest;

  public UpdateStaffCommand(Long id, PutStaffRequest putStaffRequest) {
    super(id);
    this.putStaffRequest = putStaffRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.STAFF;
  }
}
