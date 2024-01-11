package com.lipalater.loan.infrastructure.loan.service;

import com.lipalater.loan.domain.loan.model.FloatingRate;
import com.lipalater.loan.domain.loan.repository.FloatingRateRepository;
import com.lipalater.loan.infrastructure.loan.entity.FloatingRateEntity;
import com.lipalater.loan.infrastructure.loan.mapper.FloatingRateMapper;
import com.lipalater.loan.infrastructure.loan.repository.FloatingRateJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class FloatingRateRepositoryImpl implements FloatingRateRepository {

  private final FloatingRateJpaRepository floatingRateJpaRepository;

  private final FloatingRateMapper floatingRateMapper;


  @Override
  public FloatingRate save(FloatingRate floatingRate) {
    FloatingRateEntity floatingRateEntity = floatingRateJpaRepository.save(
        floatingRateMapper.toEntity(floatingRate));
    floatingRateMapper.updateDomain(floatingRateEntity, floatingRate);
    return floatingRate;
  }

  @Override
  public Optional<FloatingRate> find(Long id) {
    return floatingRateJpaRepository.findById(id)
        .map(floatingRateMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    floatingRateJpaRepository.deleteById(id);
    return id;
  }

  @Override
  public Optional<FloatingRate> retrieveBaseLendingRate() {
    return floatingRateJpaRepository.findFirstByActiveIsTrueAndBaseLendingRateIsTrue().map(
        floatingRateMapper::toDomain);
  }
}
