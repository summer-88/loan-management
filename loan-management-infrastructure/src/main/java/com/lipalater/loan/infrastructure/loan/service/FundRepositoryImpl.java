package com.lipalater.loan.infrastructure.loan.service;

import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.domain.loan.repository.FundRepository;
import com.lipalater.loan.infrastructure.loan.mapper.FundMapper;
import com.lipalater.loan.infrastructure.loan.repository.FundJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class FundRepositoryImpl implements FundRepository {

  private final FundJpaRepository fundJpaRepository;

  private final FundMapper fundMapper;

  @Override
  public Fund save(Fund fund) {
    return fundMapper.toDomain(fundJpaRepository.save(fundMapper.toEntity(fund)));
  }

  @Override
  public Optional<Fund> find(Long id) {
    return fundJpaRepository.findById(id).map(fundMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }

  @Override
  public List<Fund> findAll() {
    return fundJpaRepository.findAll().stream().map(fundMapper::toDomain).toList();
  }
}
