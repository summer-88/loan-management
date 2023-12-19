package com.lipalater.loan.infrastracture.accounting.mapper;

import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureDTO;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureSaveCommand;
import com.lipalater.loan.infrastracture.accounting.entity.GLClosureEntity;
import com.lipalater.loan.infrastracture.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class GLClosureMapper extends
    BaseMapper<GLClosure, GLClosureDTO, GLClosureEntity, GLClosureSaveCommand> {

  @Override
  @Named("toDomain")
  @Mapping(target = "officeName", source = "office.name")
  @Mapping(target = "officeId", source = "office.id")
  public abstract GLClosure toDomain(GLClosureEntity entity);

  @Override
  @Named("toEntity")
  @Mapping(target = "office", expression = "java(com.lipalater.loan.infrastracture.common.convert.IdToEntityConvert.handle(com.lipalater.loan.infrastracture.organisation.entity.OfficeEntity.class, domain.getOfficeId()))")
  public abstract GLClosureEntity toEntity(GLClosure domain);
}
