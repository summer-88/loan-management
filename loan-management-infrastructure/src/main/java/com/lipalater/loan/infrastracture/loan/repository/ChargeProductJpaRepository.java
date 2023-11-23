package com.lipalater.loan.infrastracture.loan.repository;

import com.lipalater.loan.infrastracture.loan.entity.ChargeProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChargeProductJpaRepository extends JpaRepository<ChargeProductEntity, Integer> {

    Page<ChargeProductEntity> findByName(String name, Pageable pageable);
}
