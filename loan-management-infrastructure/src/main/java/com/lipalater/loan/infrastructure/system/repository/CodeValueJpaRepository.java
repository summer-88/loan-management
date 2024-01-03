package com.lipalater.loan.infrastructure.system.repository;

import com.lipalater.loan.infrastructure.system.entity.CodeValueEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CodeValueJpaRepository extends JpaRepository<CodeValueEntity, Long> {

  Optional<CodeValueEntity> findByNameIgnoreCase(String name);
}
