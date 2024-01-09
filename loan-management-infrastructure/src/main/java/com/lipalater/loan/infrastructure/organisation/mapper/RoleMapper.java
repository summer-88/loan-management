package com.lipalater.loan.infrastructure.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.organization.role.PostRoleRequest;
import com.lipalater.loan.dto.organization.role.PutRoleRequest;
import com.lipalater.loan.dto.organization.role.RoleDTO;
import com.lipalater.loan.dto.organization.role.RoleDetailDTO;
import com.lipalater.loan.dto.organization.role.RoleSaveCmd;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import com.lipalater.loan.infrastructure.organisation.entity.RoleEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class RoleMapper extends BaseMapper<Role, RoleDTO, RoleEntity, RoleSaveCmd> {

  public abstract Role postRequestToDomain(PostRoleRequest request);

  public abstract Role putRequestToDomain(PutRoleRequest request);

  @Named("toDetail")
  public abstract RoleDetailDTO toDetail(Role role);
}
