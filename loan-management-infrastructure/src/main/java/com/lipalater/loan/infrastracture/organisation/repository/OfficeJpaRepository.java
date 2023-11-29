package com.lipalater.loan.infrastracture.organisation.repository;

import com.lipalater.loan.infrastracture.organisation.entity.OfficeEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface OfficeJpaRepository extends JpaRepository<OfficeEntity, Integer>,
    JpaSpecificationExecutor<OfficeEntity> {
  Optional<OfficeEntity> findByNameIgnoreCase(String name);
}