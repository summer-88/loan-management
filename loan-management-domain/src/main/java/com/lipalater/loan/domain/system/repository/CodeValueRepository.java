package com.lipalater.loan.domain.system.repository;

import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.domain.system.model.CodeValue;
import java.util.List;

public interface CodeValueRepository extends BaseRepository<CodeValue, Long> {

  CodeValue findByLabelIgnoreCase(String label);

  List<CodeValue> findByCodeId(Long codeId);

  CodeValue findByCodeNameAndId(String codeName, Long id);

  List<CodeValue> findByCodeName(String codeName);
}
