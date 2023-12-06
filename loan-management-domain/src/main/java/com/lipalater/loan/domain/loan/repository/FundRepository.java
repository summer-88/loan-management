package com.lipalater.loan.domain.loan.repository;

import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.util.List;

public interface FundRepository extends BaseRepository<Fund, Long> {

  List<Fund> findAll();
}
