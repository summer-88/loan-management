package com.lipalater.loan.infrastructure.system.mapper;

import com.lipalater.loan.domain.system.model.Code;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.system.code.CodeDTO;
import com.lipalater.loan.dto.system.code.PostCodeRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class CodeMapper extends
    BaseMapper<Code, CodeDTO> {

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "systemDefined", ignore = true)
  @Mapping(target = "values", ignore = true)
  public abstract Code postRequestToDomain(PostCodeRequest request);

  @Override
  @Named("toDTO")
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  public abstract CodeDTO toDTO(Code domain);
}
