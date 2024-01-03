package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.product.model.LoanProductFloatingRates;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanProductFloatingRatesEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class, uses = {LoanProductMapper.class,
    FloatingRateMapper.class})
public interface LoanProductFloatingRatesMapper {

  LoanProductFloatingRates toDomain(LoanProductFloatingRatesEntity loanProductFloatingRatesEntity);

  LoanProductFloatingRatesEntity toEntity(LoanProductFloatingRates loanProductFloatingRates);

  void updateDomain(LoanProductFloatingRatesEntity loanProductFloatingRatesEntity,
      @MappingTarget LoanProductFloatingRates loanProductFloatingRates);

  void updateEntity(LoanProductFloatingRates loanProductFloatingRates,
      @MappingTarget LoanProductFloatingRatesEntity loanProductFloatingRatesEntity);
}
