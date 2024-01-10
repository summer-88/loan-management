package com.lipalater.loan.infrastructure.system.mapper;

import com.lipalater.loan.domain.system.model.Configuration;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.system.configuration.ConfigurationDTO;
import com.lipalater.loan.dto.system.configuration.PutConfigurationRequest;
import com.lipalater.loan.dto.system.configuration.UpdateConfigurationsCommand;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import com.lipalater.loan.infrastructure.system.entity.ConfigurationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class ConfigurationMapper extends
    BaseMapper<Configuration, ConfigurationDTO, ConfigurationEntity, UpdateConfigurationsCommand> {

  public abstract Configuration putRequestToDomain(PutConfigurationRequest request);
}
