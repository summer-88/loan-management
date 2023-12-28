package com.lipalater.loan.app.loan.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.fund.PutFundRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateFundCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = -610385069366512515L;

  private Long id;

  private String name;

  public UpdateFundCommand(Long id, PutFundRequest putFundRequest) {
    super(id);
    this.name = putFundRequest.getName();
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.FUND;
  }
}
