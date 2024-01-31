package com.lipalater.loan.infrastructure.accounting.mapper;

import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.accounting.model.OpeningBalance;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.accounting.journal.JournalEntryDTO;
import com.lipalater.loan.dto.accounting.journal.OpeningBalanceDTO;
import com.lipalater.loan.dto.accounting.journal.PostJournalEntryRequest;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class JournalEntryMapper extends
    BaseMapper<JournalEntry, JournalEntryDTO> {

  public abstract JournalEntry postRequestToDomain(PostJournalEntryRequest postJournalEntryRequest);

  @Override
  @Named("toDTO")
  @Mapping(target = "officeName", source = "office.name")
  @Mapping(target = "officeId", source = "office.id")
  @Mapping(target = "glAccountName", source = "glAccount.name")
  @Mapping(target = "glAccountId", source = "glAccount.id")
  @Mapping(target = "glAccountCode", source = "glAccount.glCode")
  @Mapping(target = "glAccountType", source = "glAccount.type")
  @Mapping(target = "loanTransactionType", expression = "java(domain.getLoanTransaction() == null ? null : domain.getLoanTransaction().getTypeOf())")
  @Mapping(target = "reference", source = "referenceNumber")
  public abstract JournalEntryDTO toDTO(JournalEntry domain);

  @Mapping(target = "officeName", source = "office.name")
  @Mapping(target = "officeId", source = "office.id")
  public abstract OpeningBalanceDTO toOpeningBalanceDTO(OpeningBalance openingBalance);
}
