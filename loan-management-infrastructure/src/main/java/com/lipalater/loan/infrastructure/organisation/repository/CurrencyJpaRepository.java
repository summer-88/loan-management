package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.infrastructure.organisation.entity.CurrencyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CurrencyJpaRepository extends JpaRepository<CurrencyEntity, Long> {

}
