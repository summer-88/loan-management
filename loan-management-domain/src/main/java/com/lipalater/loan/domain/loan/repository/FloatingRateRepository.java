package com.lipalater.loan.domain.loan.repository;

import com.lipalater.loan.domain.loan.model.FloatingRate;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.util.Optional;

public interface FloatingRateRepository extends BaseRepository<FloatingRate, Long> {

  Optional<FloatingRate> retrieveBaseLendingRate();

}
