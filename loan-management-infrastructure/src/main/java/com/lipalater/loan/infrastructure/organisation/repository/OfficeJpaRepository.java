package com.lipalater.loan.infrastructure.organisation.repository;

import com.lipalater.loan.infrastructure.organisation.entity.OfficeEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface OfficeJpaRepository extends JpaRepository<OfficeEntity, Long>,
    JpaSpecificationExecutor<OfficeEntity> {

  Optional<OfficeEntity> findByNameIgnoreCase(String name);
}