package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.product.model.LoanProductConfigurableAttributes;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanProductConfigurableAttributesEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class, uses = {LoanProductMapper.class})
public interface LoanProductConfigurableAttributesMapper {

  LoanProductConfigurableAttributes toDomain(
      LoanProductConfigurableAttributesEntity loanProductConfigurableAttributesEntity);

  LoanProductConfigurableAttributesEntity toEntity(
      LoanProductConfigurableAttributes loanProductConfigurableAttributes);

  void updateDomain(
      LoanProductConfigurableAttributesEntity loanProductConfigurableAttributesEntity,
      @MappingTarget LoanProductConfigurableAttributes loanProductConfigurableAttributes);

  void updateEntity(LoanProductConfigurableAttributes loanProductConfigurableAttributes,
      @MappingTarget LoanProductConfigurableAttributesEntity loanProductConfigurableAttributesEntity);
}
