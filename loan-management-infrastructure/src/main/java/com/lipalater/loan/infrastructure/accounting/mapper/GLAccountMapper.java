package com.lipalater.loan.infrastructure.accounting.mapper;

import com.lipalater.loan.domain.accounting.model.GLAccount;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountDTO;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountSaveCommand;
import com.lipalater.loan.dto.accounting.glaccount.PostGLAccountRequest;
import com.lipalater.loan.dto.accounting.glaccount.PutGLAccountRequest;
import com.lipalater.loan.infrastructure.accounting.entity.GLAccountEntity;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class GLAccountMapper extends
    BaseMapper<GLAccount, GLAccountDTO, GLAccountEntity, GLAccountSaveCommand> {

  @Override
  @Named("toDomain")
  @Mapping(target = "parentId", source = "parent.id")
  @Mapping(target = "parentName", source = "parent.name")
  @Mapping(target = "parentCode", source = "parent.glCode")
  public abstract GLAccount toDomain(GLAccountEntity entity);

  @Override
  @Named("toEntity")
  @Mapping(target = "parent", expression = "java(com.lipalater.loan.infrastructure.common.convert.IdToEntityConvert.handle(com.lipalater.loan.infrastructure.accounting.entity.GLAccountEntity.class, domain.getParentId()))")
  public abstract GLAccountEntity toEntity(GLAccount domain);

  public abstract GLAccount postRequestToDomain(PostGLAccountRequest request);

  public abstract GLAccount putRequestToDomain(PutGLAccountRequest request);
}
