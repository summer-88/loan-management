package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.domain.organisation.model.AllCurrency;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AllCurrencyRepository extends JpaRepository<AllCurrency, Long> {

  Optional<AllCurrency> findByCode(String code);
}