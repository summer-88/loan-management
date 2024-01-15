package com.lipalater.loan.infrastructure.system.repository;

import com.lipalater.loan.domain.system.model.CodeValue;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CodeValueJpaRepository extends JpaRepository<CodeValue, Long> {

  Optional<CodeValue> findByLabelIgnoreCase(String name);

  List<CodeValue> findByCode_Id(Long codeId);

  CodeValue findByCode_NameAndId(String codeName, Long id);

  List<CodeValue> findByCode_Name(String codeName);
}
