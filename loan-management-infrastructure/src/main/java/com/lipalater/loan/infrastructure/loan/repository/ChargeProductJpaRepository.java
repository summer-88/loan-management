package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.infrastructure.loan.entity.ChargeProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChargeProductJpaRepository extends
    JpaRepository<ChargeProductEntity, Long> {

  Page<ChargeProductEntity> findByName(String name, Pageable pageable);
}
