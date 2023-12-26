package com.lipalater.loan.infrastructure.accounting.service;

import com.lipalater.loan.domain.accounting.model.JournalEntry;
import com.lipalater.loan.domain.accounting.repository.JournalEntryRepository;
import com.lipalater.loan.infrastructure.accounting.entity.JournalEntryEntity;
import com.lipalater.loan.infrastructure.accounting.mapper.JournalEntryMapper;
import com.lipalater.loan.infrastructure.accounting.repository.JournalEntryJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Repository
public class JournalEntryRepositoryImpl implements JournalEntryRepository {

  private final JournalEntryMapper journalEntryMapper;

  private final JournalEntryJpaRepository journalEntryJpaRepository;

  @Override
  @Transactional
  public JournalEntry save(JournalEntry journalEntry) {
    JournalEntryEntity entity = journalEntryMapper.toEntity(journalEntry);
    entity = journalEntryJpaRepository.saveAndFlush(entity);
    return journalEntryMapper.toDomain(entity);
  }

  @Override
  @Transactional
  public Optional<JournalEntry> find(Long id) {
    return journalEntryJpaRepository.findById(id).map(journalEntryMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }

  @Override
  @Transactional
  public List<JournalEntry> saveAll(List<JournalEntry> journalEntries) {
    return journalEntryMapper.toDomainList(
        journalEntryJpaRepository.saveAll(journalEntryMapper.toEntityList(journalEntries)));
  }
}
