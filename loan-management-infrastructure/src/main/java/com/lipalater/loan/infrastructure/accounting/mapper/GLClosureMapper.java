package com.lipalater.loan.infrastructure.accounting.mapper;

import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureDTO;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureSaveCommand;
import com.lipalater.loan.dto.accounting.glclosure.PostGLClosureRequest;
import com.lipalater.loan.dto.accounting.glclosure.PutGLClosureRequest;
import com.lipalater.loan.infrastructure.accounting.entity.GLClosureEntity;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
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
  @Mapping(target = "office", expression = "java(com.lipalater.loan.infrastructure.common.convert.IdToEntityConvert.handle(com.lipalater.loan.infrastructure.organisation.entity.OfficeEntity.class, domain.getOfficeId()))")
  public abstract GLClosureEntity toEntity(GLClosure domain);

  public abstract GLClosure postRequestToDomain(PostGLClosureRequest request);

  public abstract GLClosure putRequestToDomain(PutGLClosureRequest request);
}
