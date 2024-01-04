package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.product.model.LoanProductGuaranteeDetails;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanProductGuaranteeDetailsEntity;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class, uses = {LoanProductMapper.class})
public interface LoanProductGuaranteeDetailsMapper {

  LoanProductGuaranteeDetails toDomain(
      LoanProductGuaranteeDetailsEntity loanProductGuaranteeDetailsEntity);

  LoanProductGuaranteeDetailsEntity toEntity(
      LoanProductGuaranteeDetails loanProductGuaranteeDetails);
}
