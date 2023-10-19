package com.lipalater.loan.infrastracture.customer.repository;

import com.lipalater.loan.infrastracture.customer.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerEntityRepository extends JpaRepository<CustomerEntity, Integer> {
}