package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanProductInterestRecalculationDetails;
import com.lipalater.loan.infrastracture.config.MapstructMapperConfig;
import com.lipalater.loan.infrastracture.loan.entity.LoanProductInterestRecalculationDetailsEntity;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class)
public interface LoanProductInterestRecalculationDetailsMapper {

  LoanProductInterestRecalculationDetails toDomain(
      LoanProductInterestRecalculationDetailsEntity loanProductInterestRecalculationDetailsEntity);

  LoanProductInterestRecalculationDetailsEntity toEntity(
      LoanProductInterestRecalculationDetails loanProductInterestRecalculationDetails);
}
