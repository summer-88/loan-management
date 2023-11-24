package com.lipalater.loan.infrastracture.accounting.repository;

import com.lipalater.loan.infrastracture.accounting.entity.JournalEntryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JournalEntryJpaRepository extends JpaRepository<JournalEntryEntity, Integer> {

}