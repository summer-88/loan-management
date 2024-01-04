package com.lipalater.loan.infrastructure.system.repository;

import com.lipalater.loan.infrastructure.system.entity.CodeEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CodeJpaRepository extends JpaRepository<CodeEntity, Long> {

  Optional<CodeEntity> findByNameIgnoreCase(String name);
}
