package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanProductGuaranteeDetails;
import com.lipalater.loan.infrastracture.config.MapstructMapperConfig;
import com.lipalater.loan.infrastracture.loan.entity.LoanProductGuaranteeDetailsEntity;
import org.mapstruct.Mapper;

@Mapper(config = MapstructMapperConfig.class)
public interface LoanProductGuaranteeDetailsMapper {

  LoanProductGuaranteeDetails toDomain(
      LoanProductGuaranteeDetailsEntity loanProductGuaranteeDetailsEntity);

  LoanProductGuaranteeDetailsEntity toEntity(
      LoanProductGuaranteeDetails loanProductGuaranteeDetails);
}
