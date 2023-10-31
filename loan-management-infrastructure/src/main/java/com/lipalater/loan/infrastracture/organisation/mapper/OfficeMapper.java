package com.lipalater.loan.infrastracture.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.infrastracture.organisation.entity.OfficeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OfficeMapper {
    @Mapping(target = "parentName", source = "officeEntity.parent.name")
    @Mapping(target = "parentId", source = "officeEntity.parent.id")
    Office toDomain(OfficeEntity officeEntity);

    @Mapping(target = "parent", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    OfficeEntity toEntity(Office office);
}
