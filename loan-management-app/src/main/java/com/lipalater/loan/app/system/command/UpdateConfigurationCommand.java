package com.lipalater.loan.app.system.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.system.configuration.PutConfigurationRequest;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateConfigurationCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = -6539295003594205950L;

  private final PutConfigurationRequest putConfigurationRequest;

  public UpdateConfigurationCommand(Long id, PutConfigurationRequest putConfigurationRequest) {
    super(id);
    this.putConfigurationRequest = putConfigurationRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CONFIGURATION;
  }
}
