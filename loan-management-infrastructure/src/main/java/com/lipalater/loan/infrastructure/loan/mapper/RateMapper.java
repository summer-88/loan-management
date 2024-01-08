package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.Rate;
import com.lipalater.loan.dto.loan.rate.RateDto;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.RateEntity;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class)
public interface RateMapper {

  void updateRate(RateEntity rateEntity, @MappingTarget Rate rate);

  RateEntity toEntity(Rate rate);

  Rate toDomain(RateEntity rateEntity);

  List<Rate> toDomainList(List<RateEntity> rateEntities);

  List<RateEntity> toEntityList(List<Rate> rates);

  RateDto toDto(Rate rate);

  List<RateDto> toDtoList(List<Rate> rates);
}
