package com.lipalater.loan.infrastructure.accounting.mapper;

import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureDTO;
import com.lipalater.loan.dto.accounting.glclosure.PostGLClosureRequest;
import com.lipalater.loan.dto.accounting.glclosure.PutGLClosureRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class GLClosureMapper extends
    BaseMapper<GLClosure, GLClosureDTO> {

  @Mapping(target = "office", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.organisation.model.Office.class, request.getOfficeId()))")
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "deleted", ignore = true)
  public abstract GLClosure postRequestToDomain(PostGLClosureRequest request);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "office", ignore = true)
  @Mapping(target = "deleted", ignore = true)
  @Mapping(target = "closingDate", ignore = true)
  public abstract GLClosure putRequestToDomain(PutGLClosureRequest request);

  @Override
  @Named("toDTO")
  @Mapping(target = "officeId", source = "office.id")
  @Mapping(target = "officeName", source = "office.name")
  public abstract GLClosureDTO toDTO(GLClosure domain);
}
