package com.lipalater.loan.infrastracture.customer.repository;

import com.lipalater.loan.infrastracture.customer.entity.CustomerEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CustomerJpaRepository extends JpaRepository<CustomerEntity, Long>,
    JpaSpecificationExecutor<CustomerEntity> {

  Optional<CustomerEntity> findByPhoneNumber(String phoneNumber);

  Optional<CustomerEntity> findByEmail(String email);
}