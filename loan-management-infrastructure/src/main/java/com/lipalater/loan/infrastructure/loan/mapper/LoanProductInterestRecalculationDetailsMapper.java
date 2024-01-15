package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class, uses = {LoanProductMapper.class})
public interface LoanProductInterestRecalculationDetailsMapper {

}
