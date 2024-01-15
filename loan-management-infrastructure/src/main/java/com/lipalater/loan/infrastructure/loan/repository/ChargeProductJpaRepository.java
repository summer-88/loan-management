package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChargeProductJpaRepository extends
    JpaRepository<ChargeProduct, Long> {

  Page<ChargeProduct> findByName(String name, Pageable pageable);
}
