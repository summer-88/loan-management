package com.lipalater.loan.infrastracture.accounting.repository;

import com.lipalater.loan.infrastracture.accounting.entity.GLClosureEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface GLClosureJpaRepository extends JpaRepository<GLClosureEntity, Long>,
    JpaSpecificationExecutor<GLClosureEntity> {

  Optional<GLClosureEntity> findFirstByOfficeIdOrderByClosingDateDesc(Long officeId);
}
