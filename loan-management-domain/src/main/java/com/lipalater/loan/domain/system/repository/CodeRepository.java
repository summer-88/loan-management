package com.lipalater.loan.domain.system.repository;

import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.domain.system.model.Code;
import java.util.List;

public interface CodeRepository extends BaseRepository<Code, Long> {

  Code findByNameIgnoreCase(String name);

  List<Code> findAll();
}
