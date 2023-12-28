package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanProduct;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import com.lipalater.loan.infrastructure.loan.entity.LoanProductEntity;
import java.util.Optional;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(config = MapstructMapperConfig.class, uses = {FundMapper.class, RateMapper.class,
    ChargeProductMapper.class, FloatingRateMapper.class, LoanProductRelatedDetailMapper.class,
    LoanProductMinMaxConstraintsMapper.class, LoanProductTrancheDetailsMapper.class,
})
public interface LoanProductMapper {

  void updateDomain(LoanProductEntity loanProductEntity,
      @MappingTarget LoanProduct loanProduct);

  @Mapping(target = "borrowerCycleVariations.loanProduct", ignore = true)
  @Mapping(target = "loanProductInterestRecalculationDetails.loanProduct", ignore = true)
  LoanProduct toDomain(LoanProductEntity loanProductEntity);

  @Mapping(target = "loanProductInterestRecalculationDetails", ignore = true)
  LoanProductEntity toEntity(LoanProduct loanProduct);

  @AfterMapping
  default void setLoanProduct(@MappingTarget LoanProduct loanProduct) {
    Optional.ofNullable(loanProduct.getLoanProductInterestRecalculationDetails()).ifPresent(
        loanProductInterestRecalculationDetails -> loanProductInterestRecalculationDetails
            .setLoanProduct(loanProduct)
    );
  }

}
