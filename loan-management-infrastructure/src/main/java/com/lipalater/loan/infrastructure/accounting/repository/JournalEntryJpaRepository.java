package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.infrastructure.accounting.entity.JournalEntryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JournalEntryJpaRepository extends JpaRepository<JournalEntryEntity, Integer> {

}