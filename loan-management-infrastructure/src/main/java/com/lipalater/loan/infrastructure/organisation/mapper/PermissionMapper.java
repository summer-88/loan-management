package com.lipalater.loan.infrastructure.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.Permission;
import com.lipalater.loan.dto.organization.permission.PermissionDTO;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

@Mapper(config = MapstructMapperConfig.class)
public interface PermissionMapper {

  @Named("toDTO")
  PermissionDTO toDTO(Permission permission);

  @IterableMapping(qualifiedByName = "toDTO")
  List<PermissionDTO> toDTOList(List<Permission> permissionList);

}
