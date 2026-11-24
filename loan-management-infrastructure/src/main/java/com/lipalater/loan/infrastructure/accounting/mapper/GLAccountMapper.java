package com.lipalater.loan.infrastructure.accounting.mapper;

import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountDTO;
import com.lipalater.loan.dto.accounting.glaccount.PostGLAccountRequest;
import com.lipalater.loan.dto.accounting.glaccount.PutGLAccountRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class GLAccountMapper extends
    BaseMapper<GLAccount, GLAccountDTO> {

  @Mapping(target = "parent", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.accounting.model.GLAccount.class, request.getParentId()))")
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "nameDecorated", ignore = true)
  @Mapping(target = "children", ignore = true)
  public abstract GLAccount postRequestToDomain(PostGLAccountRequest request);

  @Mapping(target = "parent", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.accounting.model.GLAccount.class, request.getParentId()))")
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdBy", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedBy", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  @Mapping(target = "nameDecorated", ignore = true)
  @Mapping(target = "children", ignore = true)
  public abstract GLAccount putRequestToDomain(PutGLAccountRequest request);

  @Override
  @Named("toDTO")
  @Mapping(target = "parentId", source = "parent.id")
  @Mapping(target = "parentName", source = "parent.name")
  @Mapping(target = "parentCode", source = "parent.glCode")
  public abstract GLAccountDTO toDTO(GLAccount domain);
}
