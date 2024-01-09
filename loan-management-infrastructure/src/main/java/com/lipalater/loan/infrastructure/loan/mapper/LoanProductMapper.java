package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.dto.loan.product.GetLoanProductPageResponse;
import com.lipalater.loan.dto.loan.product.GetLoanProductsResponse;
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

  @Mapping(target = "loanProductInterestRecalculationDetails.loanProduct", ignore = true)
  @Mapping(target = "loanProductGuaranteeDetails.loanProduct", ignore = true)
  @Mapping(target = "loanConfigurableAttributes.loanProduct", ignore = true)
  @Mapping(target = "floatingRates.loanProduct", ignore = true)
  @Mapping(target = "variableInstallmentConfig.loanProduct", ignore = true)
  void updateDomain(LoanProductEntity loanProductEntity,
      @MappingTarget LoanProduct loanProduct);

  @Mapping(target = "loanProductInterestRecalculationDetails.loanProduct", ignore = true)
  @Mapping(target = "loanProductGuaranteeDetails.loanProduct", ignore = true)
  @Mapping(target = "loanConfigurableAttributes.loanProduct", ignore = true)
  @Mapping(target = "floatingRates.loanProduct", ignore = true)
  @Mapping(target = "variableInstallmentConfig.loanProduct", ignore = true)
  LoanProduct toDomain(LoanProductEntity loanProductEntity);

  @Mapping(target = "loanProductInterestRecalculationDetails.loanProduct", ignore = true)
  @Mapping(target = "loanProductGuaranteeDetails.loanProduct", ignore = true)
  @Mapping(target = "loanConfigurableAttributes.loanProduct", ignore = true)
  @Mapping(target = "floatingRates.loanProduct", ignore = true)
  @Mapping(target = "variableInstallmentConfig.loanProduct", ignore = true)
  LoanProductEntity toEntity(LoanProduct loanProduct);

  @Mapping(target = "status", ignore = true)
  @Mapping(target = "repaymentStartDateType", ignore = true)
  @Mapping(target = "repaymentFrequencyType", ignore = true)
  @Mapping(target = "repaymentEvery", ignore = true)
  @Mapping(target = "principalVariationsForBorrowerCycle", ignore = true)
  @Mapping(target = "principalThresholdForLastInstalment", ignore = true)
  @Mapping(target = "principal", ignore = true)
  @Mapping(target = "numberOfRepaymentVariationsForBorrowerCycle", ignore = true)
  @Mapping(target = "minPrincipal", ignore = true)
  @Mapping(target = "maxPrincipal", ignore = true)
  @Mapping(target = "isInterestRecalculationEnabled", ignore = true)
  @Mapping(target = "interestType", ignore = true)
  @Mapping(target = "interestRecalculationData", ignore = true)
  @Mapping(target = "interestRateVariationsForBorrowerCycle", ignore = true)
  @Mapping(target = "interestRatePerPeriod", ignore = true)
  @Mapping(target = "interestRateFrequencyType", ignore = true)
  @Mapping(target = "interestCalculationPeriodType", ignore = true)
  @Mapping(target = "endDate", ignore = true)
  @Mapping(target = "daysInYearType", ignore = true)
  @Mapping(target = "daysInMonthType", ignore = true)
  @Mapping(target = "annualInterestRate", ignore = true)
  @Mapping(target = "amortizationType", ignore = true)
  @Mapping(target = "currency", ignore = true)
  GetLoanProductsResponse toGetLoanProductsResponse(LoanProduct loanProduct);

  @Mapping(target = "productGroup", ignore = true)
  GetLoanProductPageResponse toGetLoanProductPageResponse(LoanProduct loanProduct);

  @AfterMapping
  default void setLoanProduct(@MappingTarget LoanProduct loanProduct) {
    Optional.ofNullable(loanProduct.getLoanProductInterestRecalculationDetails()).ifPresent(
        loanProductInterestRecalculationDetails -> loanProductInterestRecalculationDetails
            .setLoanProduct(loanProduct)
    );
    Optional.ofNullable(loanProduct.getLoanProductGuaranteeDetails()).ifPresent(
        loanProductGuaranteeDetails -> loanProductGuaranteeDetails.setLoanProduct(loanProduct)
    );
    Optional.ofNullable(loanProduct.getLoanConfigurableAttributes()).ifPresent(
        loanConfigurableAttributes -> loanConfigurableAttributes.setLoanProduct(loanProduct)
    );
    Optional.ofNullable(loanProduct.getFloatingRates()).ifPresent(
        floatingRates -> floatingRates.setLoanProduct(loanProduct)
    );
    Optional.ofNullable(loanProduct.getVariableInstallmentConfig()).ifPresent(
        variableInstallmentConfig -> variableInstallmentConfig.setLoanProduct(loanProduct)
    );
  }

  @AfterMapping
  default void setLoanProduct(@MappingTarget LoanProductEntity loanProductEntity) {
    Optional.ofNullable(loanProductEntity.getLoanProductInterestRecalculationDetails()).ifPresent(
        loanProductInterestRecalculationDetails -> loanProductInterestRecalculationDetails
            .setLoanProduct(loanProductEntity)
    );
    Optional.ofNullable(loanProductEntity.getLoanProductGuaranteeDetails()).ifPresent(
        loanProductGuaranteeDetails -> loanProductGuaranteeDetails.setLoanProduct(loanProductEntity)
    );
    Optional.ofNullable(loanProductEntity.getLoanConfigurableAttributes()).ifPresent(
        loanConfigurableAttributes -> loanConfigurableAttributes.setLoanProduct(loanProductEntity)
    );
    Optional.ofNullable(loanProductEntity.getFloatingRates()).ifPresent(
        floatingRates -> floatingRates.setLoanProduct(loanProductEntity)
    );
    Optional.ofNullable(loanProductEntity.getVariableInstallmentConfig()).ifPresent(
        variableInstallmentConfig -> variableInstallmentConfig.setLoanProduct(loanProductEntity)
    );
  }

}
