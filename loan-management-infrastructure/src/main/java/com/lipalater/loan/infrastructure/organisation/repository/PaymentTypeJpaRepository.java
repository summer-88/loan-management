package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.infrastructure.organisation.entity.PaymentTypeEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentTypeJpaRepository extends JpaRepository<PaymentTypeEntity, Long> {

  Optional<PaymentTypeEntity> findByNameIgnoreCase(String name);
}
