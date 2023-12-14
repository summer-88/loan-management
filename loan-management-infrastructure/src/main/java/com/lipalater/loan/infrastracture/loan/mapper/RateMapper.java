package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.Rate;
import com.lipalater.loan.infrastracture.config.MapstructMapperConfig;
import com.lipalater.loan.infrastracture.loan.entity.RateEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class)
public interface RateMapper {

  void updateRate(RateEntity rateEntity, @MappingTarget Rate rate);

  RateEntity toEntity(Rate rate);

  Rate toDomain(RateEntity rateEntity);
}
