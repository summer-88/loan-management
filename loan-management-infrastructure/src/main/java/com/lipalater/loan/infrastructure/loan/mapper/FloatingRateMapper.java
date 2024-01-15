package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class, uses = {FloatingRatePeriodMapper.class})
public interface FloatingRateMapper {

}
