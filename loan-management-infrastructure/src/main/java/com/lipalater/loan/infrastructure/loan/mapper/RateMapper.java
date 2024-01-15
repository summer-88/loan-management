package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.Rate;
import com.lipalater.loan.dto.loan.rate.RateDto;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class)
public interface RateMapper {

  RateDto toDto(Rate rate);

  List<RateDto> toDtoList(List<Rate> rates);
}
