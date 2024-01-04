package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.product.model.LoanProductMinMaxConstraints;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanProductMinMaxConstraintsEntity;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class)
public interface LoanProductMinMaxConstraintsMapper {

  LoanProductMinMaxConstraints toDomain(
      LoanProductMinMaxConstraintsEntity loanProductMinMaxConstraintsEntity);

  LoanProductMinMaxConstraintsEntity toEntity(
      LoanProductMinMaxConstraints loanProductMinMaxConstraints);
}
