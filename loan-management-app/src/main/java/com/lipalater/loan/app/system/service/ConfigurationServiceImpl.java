package com.lipalater.loan.app.system.service;

import com.lipalater.loan.api.system.ConfigurationService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.system.command.UpdateConfigurationCommand;
import com.lipalater.loan.app.system.executor.query.ConfigurationQueryExecutor;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.configuration.ConfigurationDTO;
import com.lipalater.loan.dto.system.configuration.PutConfigurationRequest;
import com.lipalater.loan.infrastructure.system.mapper.ConfigurationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConfigurationServiceImpl implements ConfigurationService {

  private final ConfigurationMapper configurationMapper;

  private final ConfigurationQueryExecutor configurationQueryExecutor;

  private final SynchronousCommandProcessingService<UpdateConfigurationCommand, Result> update;

  @Override
  public SingleResponse<Result> updateConfiguration(Long id,
      PutConfigurationRequest putConfigurationRequest) {
    return update.processAndLogCommand(
        new UpdateConfigurationCommand(id, putConfigurationRequest));
  }

  @Override
  public SingleResponse<ConfigurationDTO> retrieveConfiguration(Long id) {
    return SingleResponse.of(configurationMapper.toDTO(configurationQueryExecutor.find(id)));
  }

  @Override
  public MultiResponse<ConfigurationDTO> retrieveConfigurations() {
    return MultiResponse.of(configurationMapper.toDTOList(configurationQueryExecutor.findAll()));
  }
}
