package com.lipalater.loan.infrastracture.accounting.repository;

import com.lipalater.loan.infrastracture.accounting.entity.GLAccountEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface GLAccountJpaRepository extends
    JpaRepository<GLAccountEntity, Long>, JpaSpecificationExecutor<GLAccountEntity> {

  List<GLAccountEntity> findByGlCodeOrNameIgnoreCase(String glCode, String name);
}