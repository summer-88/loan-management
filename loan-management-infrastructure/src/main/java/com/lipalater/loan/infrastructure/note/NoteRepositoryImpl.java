package com.lipalater.loan.infrastructure.note;

import com.lipalater.loan.domain.note.entity.Note;
import com.lipalater.loan.domain.note.repository.NoteRepository;
import com.lipalater.loan.infrastructure.note.repository.NoteJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class NoteRepositoryImpl implements NoteRepository {

  private final NoteJpaRepository noteJpaRepository;

  @Override
  public Note save(Note note) {
    return noteJpaRepository.saveAndFlush(note);
  }

  @Override
  public Optional<Note> find(Long id) {
    return noteJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    noteJpaRepository.deleteById(id);
    return id;
  }

  @Override
  public List<Note> findByLoanIdAndNoteTypeInOrderByCreatedAtDesc(Long loanId,
      List<String> noteTypes) {
    return noteJpaRepository.findByLoanIdAndNoteTypeInOrderByCreatedAtDesc(loanId, noteTypes);
  }
}
