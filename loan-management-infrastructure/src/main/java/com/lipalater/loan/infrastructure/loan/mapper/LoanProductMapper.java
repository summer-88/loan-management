package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.dto.loan.product.GetLoanProductPageResponse;
import com.lipalater.loan.dto.loan.product.GetLoanProductsResponse;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapstructMapperConfig.class, uses = {FundMapper.class, RateMapper.class,
    ChargeProductMapper.class, FloatingRateMapper.class, LoanProductRelatedDetailMapper.class,
    LoanProductMinMaxConstraintsMapper.class, LoanProductTrancheDetailsMapper.class,
})
public interface LoanProductMapper {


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

  @Mapping(target = "repaymentFrequencyType", source = "loanProductRelatedDetail.repaymentPeriodFrequencyType")
  @Mapping(target = "productGroupId", source = "productGroup.id")
  @Mapping(target = "principal", source = "loanProductRelatedDetail.principal")
  @Mapping(target = "minInterestRatePerPeriod", source = "loanProductMinMaxConstraints.minNominalInterestRatePerPeriod")
  @Mapping(target = "maxInterestRatePerPeriod", source = "loanProductMinMaxConstraints.maxNominalInterestRatePerPeriod")
  @Mapping(target = "interestRatePerPeriod", source = "loanProductRelatedDetail.nominalInterestRatePerPeriod")
  @Mapping(target = "interestRateFrequencyType", source = "loanProductRelatedDetail.interestPeriodFrequencyType")
  @Mapping(target = "interestType", source = "loanProductRelatedDetail.interestType")
  @Mapping(target = "interestCalculationPeriodType", source = "loanProductRelatedDetail.interestCalculationPeriodType")
  @Mapping(target = "amortizationType", source = "loanProductRelatedDetail.amortizationType")
  @Mapping(target = "productGroup", source = "productGroup.name")
  GetLoanProductPageResponse toGetLoanProductPageResponse(LoanProduct loanProduct);

}
