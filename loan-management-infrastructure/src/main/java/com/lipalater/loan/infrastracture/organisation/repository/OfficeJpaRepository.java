package com.lipalater.loan.infrastracture.organisation.repository;

import com.lipalater.loan.infrastracture.organisation.entity.OfficeEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OfficeJpaRepository extends JpaRepository<OfficeEntity, Integer> {

  Optional<OfficeEntity> findByNameIgnoreCase(String name);
}