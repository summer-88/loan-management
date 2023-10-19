package com.lipalater.loan.infrastracture.organisation.mapper;

import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.infrastracture.organisation.entity.OfficeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OfficeMapper {
    Office toDomain(OfficeEntity officeEntity);

    OfficeEntity toEntity(Office office);
}
