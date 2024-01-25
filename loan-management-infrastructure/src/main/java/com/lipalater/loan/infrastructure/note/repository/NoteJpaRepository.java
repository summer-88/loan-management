package com.lipalater.loan.infrastructure.note.repository;

import com.lipalater.loan.domain.note.entity.Note;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteJpaRepository extends JpaRepository<Note, Long> {

  List<Note> findByLoanIdAndNoteTypeInOrderByCreatedAtDesc(Long loanId, List<String> noteTypes);
}
