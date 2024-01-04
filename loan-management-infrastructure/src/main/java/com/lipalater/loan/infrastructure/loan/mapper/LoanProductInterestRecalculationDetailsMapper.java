package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.product.model.LoanProductInterestRecalculationDetails;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanProductInterestRecalculationDetailsEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class, uses = {LoanProductMapper.class})
public interface LoanProductInterestRecalculationDetailsMapper {

  @Mapping(target = "loanProduct", ignore = true)
  LoanProductInterestRecalculationDetails toDomain(
      LoanProductInterestRecalculationDetailsEntity loanProductInterestRecalculationDetailsEntity);

  @Mapping(target = "loanProduct", ignore = true)
  LoanProductInterestRecalculationDetailsEntity toEntity(
      LoanProductInterestRecalculationDetails loanProductInterestRecalculationDetails);

  @Mapping(target = "loanProduct", ignore = true)
  void updateDomain(
      LoanProductInterestRecalculationDetailsEntity loanProductInterestRecalculationDetailsEntity,
      @MappingTarget LoanProductInterestRecalculationDetails loanProductInterestRecalculationDetails);

  void updateEntity(LoanProductInterestRecalculationDetails loanProductInterestRecalculationDetails,
      @MappingTarget LoanProductInterestRecalculationDetailsEntity loanProductInterestRecalculationDetailsEntity);
}
