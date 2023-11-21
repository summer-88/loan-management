package com.lipalater.loan.infrastracture.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.UserRole;
import com.lipalater.loan.infrastracture.organisation.entity.UserRoleEntity;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserRoleMapper {

    @Named("toEntity")
    UserRoleEntity toEntity(UserRole userRole);

    @IterableMapping(qualifiedByName = "toEntity")
    List<UserRoleEntity> toEntityList(List<UserRole> userRoleList);

    @Named("toDomain")
    UserRole toDomain(UserRoleEntity userRoleEntity);

    @IterableMapping(qualifiedByName = "toDomain")
    List<UserRole> toDomainList(List<UserRoleEntity> entities);
}
