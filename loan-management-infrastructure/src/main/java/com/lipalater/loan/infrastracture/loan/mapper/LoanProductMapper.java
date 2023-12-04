package com.lipalater.loan.infrastracture.loan.mapper;

import com.lipalater.loan.domain.loan.model.LoanProduct;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.loan.product.LoanProductDTO;
import com.lipalater.loan.dto.loan.product.LoanProductSaveCmd;
import com.lipalater.loan.infrastracture.common.mapper.BaseMapper;
import com.lipalater.loan.infrastracture.loan.entity.LoanProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class LoanProductMapper extends
    BaseMapper<LoanProduct, LoanProductDTO, LoanProductEntity> {

  @Mapping(target = "frequencyType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.loan.enums.FrequencyType.class, loanProductSaveCmd.getFrequencyType()))")
  @Mapping(target = "interestRateFrequencyType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.loan.enums.FrequencyType.class, loanProductSaveCmd.getInterestRateFrequencyType()))")
  @Mapping(target = "interestType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.loan.enums.InterestType.class, loanProductSaveCmd.getInterestType()))")
  @Mapping(target = "interestRecalculationCompoundingMethod", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.loan.enums.InterestRecalculationCompoundingMethod.class, loanProductSaveCmd.getInterestRecalculationCompoundingMethod()))")
  @Mapping(target = "rescheduleStrategyMethod", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.loan.enums.RescheduleStrategyMethod.class, loanProductSaveCmd.getRescheduleStrategyMethod()))")
  @Mapping(target = "recalculationRestFrequencyType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.loan.enums.RecalculationRestFrequencyType.class, loanProductSaveCmd.getRecalculationRestFrequencyType()))")
  @Mapping(target = "preClosureInterestCalculationStrategy", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.loan.enums.PreClosureInterestCalculationStrategy.class, loanProductSaveCmd.getPreClosureInterestCalculationStrategy()))")
  @Mapping(target = "amortizationType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.loan.enums.AmortizationType.class, loanProductSaveCmd.getAmortizationType()))")
  @Mapping(target = "interestCalculationPeriodType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.loan.enums.InterestCalculationPeriodType.class, loanProductSaveCmd.getInterestCalculationPeriodType()))")
  @Mapping(target = "daysInYearType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.loan.enums.DaysInYearType.class, loanProductSaveCmd.getDaysInYearType()))")
  @Mapping(target = "daysInMonthType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.loan.enums.DaysInMonthType.class, loanProductSaveCmd.getDaysInMonthType()))")
  @Mapping(target = "transactionProcessingStrategyId", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.loan.enums.TransactionProcessingStrategyId.class, loanProductSaveCmd.getTransactionProcessingStrategyId()))")
  @Mapping(target = "accountingRule", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.loan.enums.AccountingRule.class, loanProductSaveCmd.getAccountingRule()))")
  @Mapping(target = "status", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getEnumFromString(com.lipalater.loan.domain.loan.enums.ProductStatus.class, loanProductSaveCmd.getStatus()))")
  public abstract LoanProduct cmdToDomain(LoanProductSaveCmd loanProductSaveCmd);

  @Override
  @Named("toDTO")
  @Mapping(target = "frequencyType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(loanProduct.getFrequencyType()))")
  @Mapping(target = "interestRateFrequencyType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(loanProduct.getInterestRateFrequencyType()))")
  @Mapping(target = "interestType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(loanProduct.getInterestType()))")
  @Mapping(target = "interestRecalculationCompoundingMethod", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(loanProduct.getInterestRecalculationCompoundingMethod()))")
  @Mapping(target = "rescheduleStrategyMethod", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(loanProduct.getRescheduleStrategyMethod()))")
  @Mapping(target = "recalculationRestFrequencyType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(loanProduct.getRecalculationRestFrequencyType()))")
  @Mapping(target = "preClosureInterestCalculationStrategy", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(loanProduct.getPreClosureInterestCalculationStrategy()))")
  @Mapping(target = "amortizationType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(loanProduct.getAmortizationType()))")
  @Mapping(target = "interestCalculationPeriodType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(loanProduct.getInterestCalculationPeriodType()))")
  @Mapping(target = "daysInYearType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(loanProduct.getDaysInYearType()))")
  @Mapping(target = "daysInMonthType", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(loanProduct.getDaysInMonthType()))")
  @Mapping(target = "transactionProcessingStrategyId", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(loanProduct.getTransactionProcessingStrategyId()))")
  @Mapping(target = "accountingRule", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(loanProduct.getAccountingRule()))")
  @Mapping(target = "status", expression = "java(com.lipalater.loan.domain.shared.BaseEnum.getStringFromEnum(loanProduct.getStatus()))")
  public abstract LoanProductDTO toDTO(LoanProduct loanProduct);
}
