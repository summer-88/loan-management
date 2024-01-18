package com.lipalater.loan.infrastructure.note.repository;

import com.lipalater.loan.domain.note.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteJpaRepository extends JpaRepository<Note, Long> {

}
