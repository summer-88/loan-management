package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.FloatingRate;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.FloatingRateEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class, uses = {FloatingRatePeriodMapper.class})
public interface FloatingRateMapper {

  void updateDomain(FloatingRateEntity floatingRateEntity,
      @MappingTarget FloatingRate floatingRate);

  FloatingRate toDomain(FloatingRateEntity floatingRateEntity);

  FloatingRateEntity toEntity(FloatingRate floatingRate);
}
