package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.domain.organisation.model.Currency;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CurrencyJpaRepository extends JpaRepository<Currency, Long> {

  Optional<Currency> findByCode(String code);
}
