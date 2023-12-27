package com.lipalater.loan.domain.organisation.repository;

import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.shared.BaseRepository;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface CurrencyRepository extends BaseRepository<Currency, Long> {

  Optional<Currency> findByCode(String code);

  Optional<Currency> findAllByCode(String code);

  List<Currency> findAll();

  List<Currency> findSelected();

  void saveSelected(Set<Currency> currencies);
}
