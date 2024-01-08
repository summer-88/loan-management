package com.lipalater.loan.app.loan.fund.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.fund.PostFundRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateFundCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = -4948804951106100767L;

  private String name;

  public CreateFundCommand(PostFundRequest postFundRequest) {
    this.name = postFundRequest.getName();
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.FUND;
  }
}
