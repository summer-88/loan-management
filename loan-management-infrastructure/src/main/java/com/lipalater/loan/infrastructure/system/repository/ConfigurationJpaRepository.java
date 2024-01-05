package com.lipalater.loan.infrastructure.system.repository;

import com.lipalater.loan.infrastructure.system.entity.ConfigurationEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConfigurationJpaRepository extends JpaRepository<ConfigurationEntity, Long> {

  Optional<ConfigurationEntity> findByNameIgnoreCase(String name);
}
