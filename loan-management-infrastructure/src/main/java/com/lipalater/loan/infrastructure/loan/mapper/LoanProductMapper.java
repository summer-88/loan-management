package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.dto.product.loan.GetLoanProductPageResponse;
import com.lipalater.loan.infrastructure.config.MapstructMapperConfig;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapstructMapperConfig.class, uses = {FundMapper.class, RateMapper.class,
    ChargeProductMapper.class, FloatingRateMapper.class, LoanProductRelatedDetailMapper.class,
    LoanProductMinMaxConstraintsMapper.class, LoanProductTrancheDetailsMapper.class,
})
public interface LoanProductMapper {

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
