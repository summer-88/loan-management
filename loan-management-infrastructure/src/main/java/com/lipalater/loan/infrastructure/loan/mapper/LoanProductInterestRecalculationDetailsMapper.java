package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanProductInterestRecalculationDetails;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanProductInterestRecalculationDetailsEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class, uses = {LoanProductMapper.class})
public interface LoanProductInterestRecalculationDetailsMapper {

  LoanProductInterestRecalculationDetails toDomain(
      LoanProductInterestRecalculationDetailsEntity loanProductInterestRecalculationDetailsEntity);

  LoanProductInterestRecalculationDetailsEntity toEntity(
      LoanProductInterestRecalculationDetails loanProductInterestRecalculationDetails);

  void updateDomain(
      LoanProductInterestRecalculationDetailsEntity loanProductInterestRecalculationDetailsEntity,
      @MappingTarget LoanProductInterestRecalculationDetails loanProductInterestRecalculationDetails);

  void updateEntity(LoanProductInterestRecalculationDetails loanProductInterestRecalculationDetails,
      @MappingTarget LoanProductInterestRecalculationDetailsEntity loanProductInterestRecalculationDetailsEntity);
}
