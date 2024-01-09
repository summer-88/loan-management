package com.lipalater.loan.app.loan.rate.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.rate.PutRateRequest;
import java.io.Serial;
import lombok.Getter;

@Getter
public class UpdateRateCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = 6602911674348359362L;

  private final PutRateRequest putRateRequest;

  public UpdateRateCommand(Long id, PutRateRequest putRateRequest) {
    super(id);
    this.putRateRequest = putRateRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.RATE;
  }
}
