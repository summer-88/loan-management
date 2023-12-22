package com.lipalater.loan.infrastructure.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.RolePermission;
import com.lipalater.loan.infrastructure.organisation.entity.RolePermissionEntity;
import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface RolePermissionMapper {

  @Named("toEntity")
  RolePermissionEntity toEntity(RolePermission rolePermission);

  @IterableMapping(qualifiedByName = "toEntity")
  List<RolePermissionEntity> toEntityList(List<RolePermission> rolePermissionList);

  @Named("toDomain")
  RolePermission toDomain(RolePermissionEntity rolePermissionEntity);

  @IterableMapping(qualifiedByName = "toDomain")
  List<RolePermission> toDomainList(List<RolePermissionEntity> entities);
}
