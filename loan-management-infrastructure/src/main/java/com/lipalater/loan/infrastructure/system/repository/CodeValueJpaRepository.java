package com.lipalater.loan.infrastructure.system.repository;

import com.lipalater.loan.infrastructure.system.entity.CodeValueEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CodeValueJpaRepository extends JpaRepository<CodeValueEntity, Long> {

  Optional<CodeValueEntity> findByLabelIgnoreCase(String name);

  List<CodeValueEntity> findByCodeId(Long codeId);

  CodeValueEntity findByCodeNameAndId(String codeName, Long id);

  List<CodeValueEntity> findByCodeName(String codeName);
}
