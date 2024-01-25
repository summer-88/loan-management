package com.lipalater.loan.domain.note.repository;

import com.lipalater.loan.domain.note.entity.Note;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.util.List;

public interface NoteRepository extends BaseRepository<Note, Long> {

  List<Note> findByLoanIdAndNoteTypeInOrderByCreatedAtDesc(Long loanId, List<String> noteTypes);
}
