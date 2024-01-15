package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.domain.organisation.model.Office;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface OfficeJpaRepository extends JpaRepository<Office, Long>,
    JpaSpecificationExecutor<Office> {

  Optional<Office> findByNameIgnoreCase(String name);
}