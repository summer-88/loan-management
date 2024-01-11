package com.lipalater.loan.infrastructure.organisation.mapper;

import com.lipalater.loan.domain.organisation.holiday.domain.Holiday;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.organisation.entity.HolidayEntity;
import com.lipalater.loan.infrastructure.organisation.entity.OfficeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class)
public interface HolidayMapper {

  void updateDomain(HolidayEntity holidayEntity, @MappingTarget Holiday holiday);

  HolidayEntity toEntity(Holiday holiday);

  Holiday toDomain(HolidayEntity holidayEntity);

  @Mapping(target = "parentId", source = "parent.id")
  @Mapping(target = "parentName", source = "parent.name")
  Office toDomain(OfficeEntity entity);

  @Mapping(target = "parent", expression = "java(com.lipalater.loan.infrastructure.common.convert.IdToEntityConvert.handle(com.lipalater.loan.infrastructure.organisation.entity.OfficeEntity.class, domain.getParentId()))")
  OfficeEntity toEntity(Office domain);
}
