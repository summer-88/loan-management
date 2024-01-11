package com.lipalater.loan.infrastructure.calendar.mapper;

import com.lipalater.loan.domain.calendar.domain.Calendar;
import com.lipalater.loan.infrastructure.calendar.entity.CalendarEntity;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class)
public interface CalendarMapper {

  void updateDomain(CalendarEntity calendarEntity,
      @MappingTarget Calendar calendar);

  Calendar toDomain(CalendarEntity calendarEntity);

  CalendarEntity toEntity(Calendar calendar);

}
