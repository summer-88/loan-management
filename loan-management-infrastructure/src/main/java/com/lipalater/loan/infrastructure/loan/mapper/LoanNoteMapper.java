package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.note.entity.Note;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.loan.account.LoanNoteDto;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class LoanNoteMapper extends BaseMapper<Note, LoanNoteDto> {

  @Override
  @Named("toDTO")
  @Mapping(target = "clientId", source = "client.id")
  @Mapping(target = "groupId", source = "group.id")
  @Mapping(target = "loanId", source = "loan.id")
  @Mapping(target = "loanTransactionId", source = "loanTransaction.id")
  @Mapping(target = "savingAccountId", source = "savingsAccount.id")
  public abstract LoanNoteDto toDTO(Note domain);

}
