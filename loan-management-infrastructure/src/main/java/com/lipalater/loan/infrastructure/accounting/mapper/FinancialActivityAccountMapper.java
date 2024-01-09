package com.lipalater.loan.infrastructure.accounting.mapper;

import com.lipalater.loan.domain.accounting.model.FinancialActivityAccount;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.accounting.financial.PostFinancialActivityAccountRequest;
import com.lipalater.loan.dto.accounting.financial.PutFinancialActivityAccountRequest;
import com.lipalater.loan.dto.accounting.journal.FinancialActivityAccountDTO;
import com.lipalater.loan.dto.accounting.journal.FinancialActivityAccountSaveCommand;
import com.lipalater.loan.infrastructure.accounting.entity.FinancialActivityAccountEntity;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class FinancialActivityAccountMapper extends
    BaseMapper<FinancialActivityAccount, FinancialActivityAccountDTO, FinancialActivityAccountEntity, FinancialActivityAccountSaveCommand> {

  @Override
  @Named("cmdToDomain")
  @Mapping(target = "glAccount", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.accounting.model.GLAccount.class, financialActivityAccountSaveCommand.getGlAccountId()))")
  public abstract FinancialActivityAccount cmdToDomain(
      FinancialActivityAccountSaveCommand financialActivityAccountSaveCommand);

  @Mapping(target = "glAccount", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.accounting.model.GLAccount.class, request.getGlAccountId()))")
  public abstract FinancialActivityAccount postRequestToDomain(
      PostFinancialActivityAccountRequest request);

  @Mapping(target = "glAccount", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.accounting.model.GLAccount.class, request.getGlAccountId()))")
  public abstract FinancialActivityAccount putRequestToDomain(
      PutFinancialActivityAccountRequest request);

  @Override
  @Named("toDTO")
  @Mapping(target = "glAccountName", source = "glAccount.name")
  @Mapping(target = "glAccountId", source = "glAccount.id")
  @Mapping(target = "glAccountCode", source = "glAccount.glCode")
  @Mapping(target = "mappedGLAccountType", expression = "java(com.lipalater.loan.dto.accounting.enums.FinancialActivityType.financialActivityTypeAccountTypeMap.get(domain.getFinancialActivityType()))")
  public abstract FinancialActivityAccountDTO toDTO(FinancialActivityAccount domain);
}
