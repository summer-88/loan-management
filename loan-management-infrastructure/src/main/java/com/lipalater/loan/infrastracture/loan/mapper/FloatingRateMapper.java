package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.FloatingRate;
import com.lipalater.loan.infrastracture.config.MapstructMapperConfig;
import com.lipalater.loan.infrastracture.loan.entity.FloatingRateEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class)
public interface FloatingRateMapper {

  void update(FloatingRateEntity floatingRateEntity, @MappingTarget FloatingRate floatingRate);

  FloatingRate toDomain(FloatingRateEntity floatingRateEntity);

  FloatingRateEntity toEntity(FloatingRate floatingRate);
}
