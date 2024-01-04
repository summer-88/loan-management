package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.product.model.LoanProductTrancheDetails;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanProductTrancheDetailsEntity;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class)
public interface LoanProductTrancheDetailsMapper {

  LoanProductTrancheDetails toDomain(
      LoanProductTrancheDetailsEntity loanProductTrancheDetailsEntity);

  LoanProductTrancheDetailsEntity toEntity(LoanProductTrancheDetails loanProductTrancheDetails);
}
