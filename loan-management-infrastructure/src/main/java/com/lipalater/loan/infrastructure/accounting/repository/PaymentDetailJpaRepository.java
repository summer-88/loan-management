package com.lipalater.loan.infrastructure.accounting.repository;

import com.lipalater.loan.infrastructure.accounting.entity.PaymentDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentDetailJpaRepository extends JpaRepository<PaymentDetailEntity, Long> {

}
