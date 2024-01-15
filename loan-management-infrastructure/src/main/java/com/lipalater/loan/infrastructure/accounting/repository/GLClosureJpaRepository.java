package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.domain.accounting.model.GLClosure;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface GLClosureJpaRepository extends JpaRepository<GLClosure, Long>,
    JpaSpecificationExecutor<GLClosure> {

  Optional<GLClosure> findFirstByOffice_IdOrderByClosingDateDesc(Long officeId);
}
