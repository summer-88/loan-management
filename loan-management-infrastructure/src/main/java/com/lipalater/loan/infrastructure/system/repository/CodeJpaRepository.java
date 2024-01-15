package com.lipalater.loan.infrastructure.system.repository;

import com.lipalater.loan.domain.system.model.Code;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CodeJpaRepository extends JpaRepository<Code, Long> {

  Optional<Code> findByNameIgnoreCase(String name);
}
