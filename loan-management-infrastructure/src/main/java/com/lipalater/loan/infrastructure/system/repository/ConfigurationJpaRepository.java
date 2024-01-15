package com.lipalater.loan.infrastructure.system.repository;

import com.lipalater.loan.domain.system.model.Configuration;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConfigurationJpaRepository extends JpaRepository<Configuration, Long> {

  Optional<Configuration> findByNameIgnoreCase(String name);
}
