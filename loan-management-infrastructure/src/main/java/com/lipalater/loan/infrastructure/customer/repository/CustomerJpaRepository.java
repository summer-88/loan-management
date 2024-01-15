package com.lipalater.loan.infrastructure.customer.repository;

import com.lipalater.loan.domain.customer.model.Customer;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CustomerJpaRepository extends JpaRepository<Customer, Long>,
    JpaSpecificationExecutor<Customer> {

  Optional<Customer> findByPhoneNumber(String phoneNumber);

  Optional<Customer> findByEmail(String email);
}