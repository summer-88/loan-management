package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.domain.organisation.model.PaymentType;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentTypeJpaRepository extends JpaRepository<PaymentType, Long> {

  Optional<PaymentType> findByNameIgnoreCase(String name);
}
