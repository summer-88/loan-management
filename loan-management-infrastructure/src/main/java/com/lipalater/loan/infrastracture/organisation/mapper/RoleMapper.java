package com.lipalater.loan.infrastracture.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.organization.role.RoleDTO;
import com.lipalater.loan.dto.organization.role.RoleDetailDTO;
import com.lipalater.loan.dto.organization.role.RoleSaveCmd;
import com.lipalater.loan.infrastracture.common.mapper.BaseMapper;
import com.lipalater.loan.infrastracture.organisation.entity.RoleEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class RoleMapper extends BaseMapper<Role, RoleDTO, RoleEntity> {

    public abstract Role cmdToDomain(RoleSaveCmd roleSaveCmd);

    @Override
    @Named("toDTO")
    @Mapping(target = "status" , expression ="java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(role.getStatus()))")
    public abstract RoleDTO toDTO(Role role);

    @Named("toDetail")
    @Mapping(target = "status" , expression ="java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(role.getStatus()))")
    public abstract RoleDetailDTO toDetail(Role role);
}
