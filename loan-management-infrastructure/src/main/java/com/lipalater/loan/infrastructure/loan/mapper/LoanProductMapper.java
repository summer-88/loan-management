package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanProduct;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class, uses = {FundMapper.class, RateMapper.class,
    ChargeProductMapper.class, FloatingRateMapper.class, LoanProductRelatedDetailMapper.class,
    LoanProductGuaranteeDetailsMapper.class, LoanProductBorrowerCycleVariationsMapper.class})
public interface LoanProductMapper {

  void updateDomain(LoanProductEntity loanProductEntity,
      @MappingTarget LoanProduct loanProduct);

  LoanProduct toDomain(LoanProductEntity loanProductEntity);

  @Mapping(target = "loanProductInterestRecalculationDetails", ignore = true)
  LoanProductEntity toEntity(LoanProduct loanProduct);

}
