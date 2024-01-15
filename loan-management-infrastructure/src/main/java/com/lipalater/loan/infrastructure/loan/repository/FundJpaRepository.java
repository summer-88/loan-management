package com.lipalater.loan.infrastructure.loan.repository;

import com.lipalater.loan.domain.loan.model.Fund;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface FundJpaRepository extends JpaRepository<Fund, Long>,
    JpaSpecificationExecutor<Fund> {

}
