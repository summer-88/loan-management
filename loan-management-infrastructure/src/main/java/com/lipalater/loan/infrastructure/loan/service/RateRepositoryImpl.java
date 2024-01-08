package com.lipalater.loan.infrastructure.loan.service;

import com.lipalater.loan.domain.loan.model.Rate;
import com.lipalater.loan.domain.loan.repository.RateRepository;
import com.lipalater.loan.infrastructure.loan.mapper.RateMapper;
import com.lipalater.loan.infrastructure.loan.repository.RateJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class RateRepositoryImpl implements RateRepository {

  private final RateJpaRepository rateJpaRepository;
  private final RateMapper rateMapper;

  @Override
  public Rate save(Rate rate) {
    rateMapper.updateRate(rateJpaRepository.saveAndFlush(rateMapper.toEntity(rate)), rate);
    return rate;
  }

  @Override
  public Optional<Rate> find(Long id) {
    return rateJpaRepository.findById(id).map(rateMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    rateJpaRepository.deleteById(id);
    return id;
  }

  @Override
  public List<Rate> findAll() {
    return rateMapper.toDomainList(rateJpaRepository.findAll());
  }
}
