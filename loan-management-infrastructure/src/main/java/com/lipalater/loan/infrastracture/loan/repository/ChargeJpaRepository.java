package com.lipalater.loan.infrastracture.loan.repository;

import com.lipalater.loan.infrastracture.loan.entity.ChargeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChargeJpaRepository extends JpaRepository<ChargeEntity, Integer> {

    Page<ChargeEntity> findByName(String name, Pageable pageable);
}
