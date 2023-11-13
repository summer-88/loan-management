package com.lipalater.loan.infrastracture.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.Role;
import com.lipalater.loan.dto.organization.RoleDTO;
import com.lipalater.loan.dto.organization.RoleSaveCmd;
import com.lipalater.loan.infrastracture.organisation.entity.RoleEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface RoleMapper {

    @Named("toDomain")
    Role toDomain(RoleEntity roleEntity);

    @IterableMapping(qualifiedByName = "toDomain")
    List<Role> toDomainList(List<RoleEntity> entities);

    RoleEntity toEntity(Role role);

    @Mapping(target = "status" , expression ="java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.common.enums.CommonStatus.class, roleSaveCmd.getStatus()))")
    Role cmdToDomain(RoleSaveCmd roleSaveCmd);

    @Named("toDTO")
    @Mapping(target = "status" , expression ="java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(role.getStatus()))")
    RoleDTO toDTO(Role role);

    @IterableMapping(qualifiedByName = "toDTO")
    List<RoleDTO> toDTOList(List<Role> roles);
}
