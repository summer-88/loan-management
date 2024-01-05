package com.lipalater.loan.api.system;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.configuration.ConfigurationDTO;
import com.lipalater.loan.dto.system.configuration.UpdateConfigurationCommand;

public interface ConfigurationService {

  SingleResponse<Result> updateConfiguration(Long id,
      UpdateConfigurationCommand updateConfigurationCommand);

  SingleResponse<ConfigurationDTO> retrieveConfiguration(Long id);

  MultiResponse<ConfigurationDTO> retrieveConfigurations();
}
