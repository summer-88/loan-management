package com.lipalater.loan.infrastracture.loan.repository;

import com.lipalater.loan.infrastracture.loan.entity.LoanChargeProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanChargeProductJpaRepository extends
    JpaRepository<LoanChargeProductEntity, Long> {

  Page<LoanChargeProductEntity> findByName(String name, Pageable pageable);
}
