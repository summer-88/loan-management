package com.lipalater.loan.infrastructure.calendar.mapper;

import com.lipalater.loan.domain.calendar.domain.CalendarInstance;
import com.lipalater.loan.infrastructure.calendar.entity.CalendarInstanceEntity;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class)
public interface CalendarInstanceMapper {

  void updateDomain(CalendarInstanceEntity calendarInstanceEntity,
      @MappingTarget CalendarInstance calendarInstance);

  CalendarInstance toDomain(CalendarInstanceEntity calendarInstanceEntity);

  CalendarInstanceEntity toEntity(CalendarInstance calendarInstance);

}
