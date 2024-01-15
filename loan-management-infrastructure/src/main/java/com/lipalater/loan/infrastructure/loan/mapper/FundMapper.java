package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.dto.loan.fund.FundDto;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class)
public interface FundMapper {

  FundDto toDto(Fund fund);
}
