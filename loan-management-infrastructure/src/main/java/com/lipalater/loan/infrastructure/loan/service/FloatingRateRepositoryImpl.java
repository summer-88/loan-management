package com.lipalater.loan.infrastructure.loan.service;

import com.lipalater.loan.domain.loan.model.FloatingRate;
import com.lipalater.loan.domain.loan.repository.FloatingRateRepository;
import com.lipalater.loan.infrastructure.loan.repository.FloatingRateJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class FloatingRateRepositoryImpl implements FloatingRateRepository {

  private final FloatingRateJpaRepository floatingRateJpaRepository;

  @Override
  public FloatingRate save(FloatingRate floatingRate) {
    return floatingRateJpaRepository.save(floatingRate);
  }

  @Override
  public Optional<FloatingRate> find(Long id) {
    return floatingRateJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    floatingRateJpaRepository.deleteById(id);
    return id;
  }

  @Override
  public Optional<FloatingRate> retrieveBaseLendingRate() {
    return floatingRateJpaRepository.findFirstByActiveIsTrueAndBaseLendingRateIsTrue();
  }
}
