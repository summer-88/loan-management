package com.lipalater.loan.infrastructure.loan.mapper;

import com.lipalater.loan.domain.note.entity.Note;
import com.lipalater.loan.domain.util.UserIdNameHandler;
import com.lipalater.loan.dto.loan.account.LoanNoteDto;
import com.lipalater.loan.infrastructure.common.mapper.BaseMapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {UserIdNameHandler.class})
public abstract class LoanNoteMapper extends BaseMapper<Note, LoanNoteDto> {

}
