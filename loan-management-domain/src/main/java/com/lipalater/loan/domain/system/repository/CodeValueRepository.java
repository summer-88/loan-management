package com.lipalater.loan.domain.system.repository;

import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.domain.system.model.CodeValue;

public interface CodeValueRepository extends BaseRepository<CodeValue, Long> {

  CodeValue findByNameIgnoreCase(String name);
}
