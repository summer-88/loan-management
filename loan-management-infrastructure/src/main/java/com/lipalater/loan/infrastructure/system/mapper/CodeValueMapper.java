package com.lipalater.loan.infrastructure.system.mapper;

import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.system.codevalue.CodeValueDTO;
import com.lipalater.loan.dto.system.codevalue.CodeValueSaveCommand;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import com.lipalater.loan.infrastructure.system.entity.CodeValueEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class CodeValueMapper extends
    BaseMapper<CodeValue, CodeValueDTO, CodeValueEntity, CodeValueSaveCommand> {

  @Override
  @Named("cmdToDomain")
  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  public abstract CodeValue cmdToDomain(CodeValueSaveCommand c);
}
