package com.lipalater.loan.infrastructure.accounting.mapper;

import com.lipalater.loan.domain.accounting.model.AccountingRule;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.accounting.rule.AccountingRuleDTO;
import com.lipalater.loan.dto.accounting.rule.PostAccountingRuleRequest;
import com.lipalater.loan.dto.accounting.rule.PutAccountingRuleRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class AccountingRuleMapper extends
    BaseMapper<AccountingRule, AccountingRuleDTO> {

  @Mapping(target = "accountToCredit", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.accounting.model.GLAccount.class, request.getAccountToCredit()))")
  @Mapping(target = "accountToDebit", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.accounting.model.GLAccount.class, request.getAccountToDebit()))")
  public abstract AccountingRule postRequestToDomain(PostAccountingRuleRequest request);

  @Mapping(target = "accountToCredit", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.accounting.model.GLAccount.class, request.getAccountToCredit()))")
  @Mapping(target = "accountToDebit", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.accounting.model.GLAccount.class, request.getAccountToDebit()))")
  public abstract AccountingRule putRequestToDomain(PutAccountingRuleRequest request);

  @Override
  @Named("toDTO")
  @Mapping(target = "debitAccountHead", source = "accountToDebit")
  @Mapping(target = "creditAccountHead", source = "accountToCredit")
  public abstract AccountingRuleDTO toDTO(AccountingRule accountingRule);

}
