package com.lipalater.loan.app.loan.executor;

import com.lipalater.loan.domain.note.repository.NoteRepository;
import com.lipalater.loan.dto.loan.account.LoanNoteDto;
import com.lipalater.loan.infrastructure.loan.mapper.LoanNoteMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NoteQueryExecutor {

  private final NoteRepository noteRepository;

  private final LoanNoteMapper loanNoteMapper;

  public List<LoanNoteDto> findByLoanIdAndNoteTypeInOrderByCreatedAtDesc(Long loanId,
      List<String> noteTypes) {
    return loanNoteMapper.toDTOList(
        noteRepository.findByLoanIdAndNoteTypeInOrderByCreatedAtDesc(loanId, noteTypes));
  }
}
