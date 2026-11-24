package com.lipalater.loan.infrastructure.system.mapper;

import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.system.codevalue.CodeValueDTO;
import com.lipalater.loan.dto.system.codevalue.PostCodeValueRequest;
import com.lipalater.loan.dto.system.codevalue.PutCodeValueRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;
import org.mapstruct.NullValueCheckStrategy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class},
    nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public abstract class CodeValueMapper extends
    BaseMapper<CodeValue, CodeValueDTO> {

  @Mapping(target = "code", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.system.model.Code.class, request.getCodeId()))")
  @Mapping(target = "label", source = "name")
  @Mapping(target = "id", ignore = true)
  public abstract CodeValue postRequestToDomain(PostCodeValueRequest request);

  @Mapping(target = "code", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.system.model.Code.class, request.getCodeId()))")
  @Mapping(target = "label", source = "name")
  @Mapping(target = "id", ignore = true)
  public abstract CodeValue putRequestToDomain(PutCodeValueRequest request);

  @Override
  @Named("toDTO")
  @Mapping(target = "name", source = "label")
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  public abstract CodeValueDTO toDTO(CodeValue codeValue);

}
