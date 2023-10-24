package com.lipalater.loan.infrastracture.loanproduct.repository;

import com.lipalater.loan.infrastracture.loanproduct.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductJpaRepository extends JpaRepository<ProductEntity, Integer> {

    List<ProductEntity> findAll();
}
