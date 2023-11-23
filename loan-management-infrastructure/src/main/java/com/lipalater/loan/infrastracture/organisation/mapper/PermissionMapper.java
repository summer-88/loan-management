package com.lipalater.loan.infrastracture.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.Permission;
import com.lipalater.loan.dto.organization.permission.PermissionDTO;
import com.lipalater.loan.infrastracture.organisation.entity.PermissionEntity;
import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PermissionMapper {

  @Named("toDTO")
  @Mapping(target = "type" , expression ="java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(permission.getType()))")
  PermissionDTO toDTO(Permission permission);

  @IterableMapping(qualifiedByName = "toDTO")
  List<PermissionDTO> toDTOList(List<Permission> permissionList);

  @Named("toDomain")
  @Mapping(target = "parentId", source = "parent.id")
  Permission toDomain(PermissionEntity permissionEntity);

  @IterableMapping(qualifiedByName = "toDomain")
  List<Permission> toDomainList(List<PermissionEntity> entities);
}
