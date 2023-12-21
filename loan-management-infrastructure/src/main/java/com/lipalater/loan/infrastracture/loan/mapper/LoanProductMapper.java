package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanProduct;
import com.lipalater.loan.infrastracture.config.MapstructMapperConfig;
import com.lipalater.loan.infrastracture.loan.entity.LoanProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class)
public interface LoanProductMapper {

  void update(LoanProductEntity loanProductEntity,
      @MappingTarget LoanProduct loanProduct);

  LoanProduct toDomain(LoanProductEntity loanProductEntity);

  @Mapping(target = "loanProductInterestRecalculationDetails", ignore = true)
  LoanProductEntity toEntity(LoanProduct loanProduct);

}
