package com.lipalater.loan.infrastracture.organisation.service;

import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.infrastracture.organisation.mapper.CurrencyMapper;
import com.lipalater.loan.infrastracture.organisation.repository.AllCurrencyRepository;
import com.lipalater.loan.infrastracture.organisation.repository.CurrencyJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@RequiredArgsConstructor
@Repository
public class CurrencyRepositoryImpl implements CurrencyRepository {

  private final CurrencyJpaRepository currencyJpaRepository;

  private final AllCurrencyRepository allCurrencyRepository;

  private final CurrencyMapper currencyMapper;

  @Override
  public List<Currency> findAll() {
    return currencyMapper.allToDomainList(allCurrencyRepository.findAll());
  }

  @Override
  public List<Currency> findSelected() {
    return currencyMapper.toDomainList(currencyJpaRepository.findAll());
  }

  @Override
  public void saveSelected(List<Currency> currencies) {
    currencyJpaRepository.deleteAll();
    currencyJpaRepository.saveAll(currencyMapper.toEntityList(currencies));
  }

  @Override
  public Currency save(Currency currency) {
    throw new UnsupportedOperationException();
  }

  @Override
  public Optional<Currency> find(Long id) {
    throw new UnsupportedOperationException();
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }
}
