package com.lipalater.loan.infrastructure.system.mapper;

import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.system.codevalue.CodeValueDTO;
import com.lipalater.loan.dto.system.codevalue.CodeValueSaveCommand;
import com.lipalater.loan.dto.system.codevalue.PostCodeValueRequest;
import com.lipalater.loan.dto.system.codevalue.PutCodeValueRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import com.lipalater.loan.infrastructure.system.entity.CodeValueEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;
import org.mapstruct.NullValueCheckStrategy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class},
    nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public abstract class CodeValueMapper extends
    BaseMapper<CodeValue, CodeValueDTO, CodeValueEntity, CodeValueSaveCommand> {

  @Override
  @Named("toEntity")
  @Mapping(target = "code", expression = "java(com.lipalater.loan.infrastructure.common.convert.IdToEntityConvert.handle(com.lipalater.loan.infrastructure.system.entity.CodeEntity.class, domain.getCodeId()))")
  @Mapping(source = "name", target = "label")
  public abstract CodeValueEntity toEntity(CodeValue domain);

  @Override
  @Named("toDomain")
  @Mapping(source = "label", target = "name")
  @Mapping(source = "code.id", target = "codeId")
  public abstract CodeValue toDomain(CodeValueEntity codeValueEntity);

  public abstract CodeValue postRequestToDomain(PostCodeValueRequest request);

  public abstract CodeValue putRequestToDomain(PutCodeValueRequest request);
}
