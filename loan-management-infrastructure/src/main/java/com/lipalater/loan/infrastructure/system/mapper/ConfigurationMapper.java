package com.lipalater.loan.infrastructure.system.mapper;

import com.lipalater.loan.domain.system.model.Configuration;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.system.configuration.ConfigurationDTO;
import com.lipalater.loan.dto.system.configuration.PutConfigurationRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class ConfigurationMapper extends
    BaseMapper<Configuration, ConfigurationDTO> {

  @Mapping(target = "trapDoor", source = "isTrapDoor")
  @Mapping(target = "id", ignore = true)
  public abstract Configuration putRequestToDomain(PutConfigurationRequest request);

  @Override
  @Named("toDTO")
  @Mapping(target = "isTrapDoor", source = "trapDoor")
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  public abstract ConfigurationDTO toDTO(Configuration domain);
}
