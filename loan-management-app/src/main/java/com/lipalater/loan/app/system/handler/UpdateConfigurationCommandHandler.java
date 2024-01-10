package com.lipalater.loan.app.system.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.system.command.UpdateConfigurationCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.system.model.Configuration;
import com.lipalater.loan.domain.system.repository.ConfigurationRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.configuration.PutConfigurationRequest;
import com.lipalater.loan.infrastructure.system.mapper.ConfigurationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CONFIGURATION, action = ActionName.UPDATE)
public class UpdateConfigurationCommandHandler implements
    CommandSourceHandler<UpdateConfigurationCommand, Result> {

  private final ConfigurationRepository configurationRepository;

  private final ConfigurationMapper configurationMapper;

  @Override
  public SingleResponse<Result> processCommand(UpdateConfigurationCommand command) {
    PutConfigurationRequest putConfigurationRequest = command.getPutConfigurationRequest();

    Configuration configuration = configurationRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory
            .notFound(EntityName.CONFIGURATION, command.getId()));
    putConfigurationRequest.setName(configuration.getName());
    putConfigurationRequest.setIsTrapDoor(configuration.getIsTrapDoor());

    Configuration domain = configurationMapper.putRequestToDomain(putConfigurationRequest);
    domain.setId(configuration.getId());

    return SingleResponse.of(Result.builder()
        .resourceId(configurationRepository.save(domain).getId())
        .build());
  }
}
