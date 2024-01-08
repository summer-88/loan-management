package com.lipalater.loan.app.loan.rate.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.rate.PostRateRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class CreateRateCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = 6602911674348359362L;

  private final PostRateRequest postRateRequest;

  public CreateRateCommand(PostRateRequest postRateRequest) {
    this.postRateRequest = postRateRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.RATE;
  }
}
