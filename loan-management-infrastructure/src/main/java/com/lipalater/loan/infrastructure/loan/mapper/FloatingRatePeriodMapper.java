package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.FloatingRatePeriod;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.FloatingRatePeriodEntity;
import java.util.List;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Named;

@Mapper(config = MapstructMapperConfig.class)
public interface FloatingRatePeriodMapper {

  @Named("toDomain")
  FloatingRatePeriod toDomain(FloatingRatePeriodEntity floatingRatePeriodEntity);

  @Named("toEntity")
  FloatingRatePeriodEntity toEntity(FloatingRatePeriod floatingRatePeriod);

  @IterableMapping(qualifiedByName = "toDomain")
  List<FloatingRatePeriod> toDomain(List<FloatingRatePeriodEntity> floatingRatePeriodEntities);

  @IterableMapping(qualifiedByName = "toEntity")
  List<FloatingRatePeriodEntity> toEntity(List<FloatingRatePeriod> floatingRatePeriods);

}
