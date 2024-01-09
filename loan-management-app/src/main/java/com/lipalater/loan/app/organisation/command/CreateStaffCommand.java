package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.organization.staff.PostStaffRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateStaffCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = -8301501904521800765L;

  private final PostStaffRequest postStaffRequest;

  public CreateStaffCommand(PostStaffRequest postStaffRequest) {
    this.postStaffRequest = postStaffRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.STAFF;
  }
}
