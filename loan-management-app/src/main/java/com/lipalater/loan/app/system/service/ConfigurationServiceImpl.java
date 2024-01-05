package com.lipalater.loan.app.system.service;

import com.lipalater.loan.api.system.ConfigurationService;
import com.lipalater.loan.app.system.executor.ConfigurationUpdateCmdExe;
import com.lipalater.loan.app.system.executor.query.ConfigurationQueryExecutor;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.configuration.ConfigurationDTO;
import com.lipalater.loan.dto.system.configuration.UpdateConfigurationCommand;
import com.lipalater.loan.infrastructure.system.mapper.ConfigurationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConfigurationServiceImpl implements ConfigurationService {

  private final ConfigurationUpdateCmdExe configurationUpdateCmdExe;

  private final ConfigurationMapper configurationMapper;

  private final ConfigurationQueryExecutor configurationQueryExecutor;

  @Override
  public SingleResponse<Result> updateConfiguration(Long id,
      UpdateConfigurationCommand updateConfigurationCommand) {
    updateConfigurationCommand.setId(id);
    return configurationUpdateCmdExe.execute(updateConfigurationCommand);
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
