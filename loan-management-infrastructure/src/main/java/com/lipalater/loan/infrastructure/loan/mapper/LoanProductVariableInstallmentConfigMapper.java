package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.product.model.LoanProductVariableInstallmentConfig;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanProductVariableInstallmentConfigEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class, uses = {LoanProductMapper.class})
public interface LoanProductVariableInstallmentConfigMapper {

  LoanProductVariableInstallmentConfig toDomain(
      LoanProductVariableInstallmentConfigEntity loanProductVariableInstallmentConfigEntity);

  LoanProductVariableInstallmentConfigEntity toEntity(
      LoanProductVariableInstallmentConfig loanProductVariableInstallmentConfig);

  void updateDomain(
      LoanProductVariableInstallmentConfigEntity loanProductVariableInstallmentConfigEntity,
      @MappingTarget LoanProductVariableInstallmentConfig loanProductVariableInstallmentConfig);

  void updateEntity(LoanProductVariableInstallmentConfig loanProductVariableInstallmentConfig,
      @MappingTarget LoanProductVariableInstallmentConfigEntity loanProductVariableInstallmentConfigEntity);
}
