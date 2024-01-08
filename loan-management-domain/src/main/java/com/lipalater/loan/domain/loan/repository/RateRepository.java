package com.lipalater.loan.domain.loan.repository;

import com.lipalater.loan.domain.loan.model.Rate;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.util.List;

public interface RateRepository extends BaseRepository<Rate, Long> {

  List<Rate> findAll();

}
