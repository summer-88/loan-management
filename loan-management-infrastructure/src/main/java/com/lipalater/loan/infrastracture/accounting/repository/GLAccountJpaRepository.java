package com.lipalater.loan.infrastracture.accounting.repository;

import com.lipalater.loan.infrastracture.accounting.entity.GLAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GLAccountJpaRepository extends
    JpaRepository<GLAccountEntity, Long> {

  GLAccountEntity findByGlCodeAndNameIgnoreCase(String glCode, String name);
}