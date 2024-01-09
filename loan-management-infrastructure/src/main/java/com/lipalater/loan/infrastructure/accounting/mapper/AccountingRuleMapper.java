package com.lipalater.loan.infrastructure.accounting.mapper;

import com.lipalater.loan.domain.accounting.model.AccountingRule;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.accounting.rule.AccountingRuleDTO;
import com.lipalater.loan.dto.accounting.rule.AccountingRuleSaveCommand;
import com.lipalater.loan.dto.accounting.rule.PostAccountingRuleRequest;
import com.lipalater.loan.dto.accounting.rule.PutAccountingRuleRequest;
import com.lipalater.loan.infrastructure.accounting.entity.AccountingRuleEntity;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class AccountingRuleMapper extends
    BaseMapper<AccountingRule, AccountingRuleDTO, AccountingRuleEntity, AccountingRuleSaveCommand> {

  @Override
  @Named("cmdToDomain")
  @Mapping(target = "accountToCredit", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.accounting.model.GLAccount.class, accountingRuleSaveCommand.getAccountToCredit()))")
  @Mapping(target = "accountToDebit", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.accounting.model.GLAccount.class, accountingRuleSaveCommand.getAccountToDebit()))")
  public abstract AccountingRule cmdToDomain(AccountingRuleSaveCommand accountingRuleSaveCommand);

  @Mapping(target = "accountToCredit", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.accounting.model.GLAccount.class, request.getAccountToCredit()))")
  @Mapping(target = "accountToDebit", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.accounting.model.GLAccount.class, request.getAccountToDebit()))")
  public abstract AccountingRule postRequestToDomain(PostAccountingRuleRequest request);

  @Mapping(target = "accountToCredit", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.accounting.model.GLAccount.class, request.getAccountToCredit()))")
  @Mapping(target = "accountToDebit", expression = "java(com.lipalater.loan.domain.shared.IdToModelHandler.handle(com.lipalater.loan.domain.accounting.model.GLAccount.class, request.getAccountToDebit()))")
  public abstract AccountingRule putRequestToDomain(PutAccountingRuleRequest request);

  @Override
  @Named("toDomain")
  @Mapping(target = "officeId", source = "office.id")
  @Mapping(target = "officeName", source = "office.name")
  public abstract AccountingRule toDomain(AccountingRuleEntity entity);

  @Override
  @Named("toEntity")
  @Mapping(target = "office", expression = "java(com.lipalater.loan.infrastructure.common.convert.IdToEntityConvert.handle(com.lipalater.loan.infrastructure.organisation.entity.OfficeEntity.class, accountingRule.getOfficeId()))")
  public abstract AccountingRuleEntity toEntity(AccountingRule accountingRule);

  @Override
  @Named("toDTO")
  @Mapping(target = "debitAccountHead", source = "accountToDebit")
  @Mapping(target = "creditAccountHead", source = "accountToCredit")
  public abstract AccountingRuleDTO toDTO(AccountingRule accountingRule);

  public AccountingRuleEntity transferRule(AccountingRule accountingRule) {
    AccountingRuleEntity accountingRuleEntity = toEntity(accountingRule);
    accountingRuleEntity.getAccountingRuleTags()
        .forEach(t -> t.setAccountingRule(accountingRuleEntity));
    return accountingRuleEntity;
  }
}
