package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.infrastructure.organisation.entity.AllCurrencyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AllCurrencyRepository extends JpaRepository<AllCurrencyEntity, Long> {

}