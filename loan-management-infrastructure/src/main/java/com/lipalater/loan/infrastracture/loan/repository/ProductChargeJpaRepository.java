package com.lipalater.loan.infrastracture.loan.repository;

import com.lipalater.loan.infrastracture.loan.entity.ProductChargeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductChargeJpaRepository extends JpaRepository<ProductChargeEntity, Integer> {

    Page<ProductChargeEntity> findByName(String name, Pageable pageable);
}
