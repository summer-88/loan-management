package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanProductInterestRecalculationDetails;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanProductInterestRecalculationDetailsEntity;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class)
public interface LoanProductInterestRecalculationDetailsMapper {

  LoanProductInterestRecalculationDetails toDomain(
      LoanProductInterestRecalculationDetailsEntity loanProductInterestRecalculationDetailsEntity);

  LoanProductInterestRecalculationDetailsEntity toEntity(
      LoanProductInterestRecalculationDetails loanProductInterestRecalculationDetails);
}
