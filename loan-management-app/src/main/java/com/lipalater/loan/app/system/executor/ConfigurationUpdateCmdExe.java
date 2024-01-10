package com.lipalater.loan.app.system.executor;

import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.system.model.Configuration;
import com.lipalater.loan.domain.system.repository.ConfigurationRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.configuration.UpdateConfigurationsCommand;
import com.lipalater.loan.infrastructure.system.mapper.ConfigurationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ConfigurationUpdateCmdExe extends
    SynchronousCommandExecutor<UpdateConfigurationsCommand, Result> {

  private final ConfigurationRepository configurationRepository;

  private final ConfigurationMapper configurationMapper;

  @Override
  public SingleResponse<Result> handler(UpdateConfigurationsCommand cmd) {
    Configuration configuration = configurationRepository.find(cmd.getId())
        .orElseThrow(() -> new NotFoundException("id not found"));
    cmd.setName(configuration.getName());
    cmd.setIsTrapDoor(configuration.getIsTrapDoor());

    return SingleResponse.of(Result.builder()
        .resourceId(configurationRepository.save(configurationMapper.cmdToDomain(cmd)).getId())
        .build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.UPDATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CONFIGURATION;
  }
}
