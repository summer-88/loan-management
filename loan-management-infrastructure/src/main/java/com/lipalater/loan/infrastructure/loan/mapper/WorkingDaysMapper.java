package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.organisation.workingdays.domain.WorkingDays;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.WorkingDaysEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class)
public interface WorkingDaysMapper {

  WorkingDays toDomain(WorkingDaysEntity entity);

  WorkingDaysEntity toEntity(WorkingDays domain);

  void updateDomain(WorkingDaysEntity entity, @MappingTarget WorkingDays domain);

}
