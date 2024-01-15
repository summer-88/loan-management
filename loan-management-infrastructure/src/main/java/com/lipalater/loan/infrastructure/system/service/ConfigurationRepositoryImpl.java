package com.lipalater.loan.infrastructure.system.service;

import com.lipalater.loan.domain.system.model.Configuration;
import com.lipalater.loan.domain.system.repository.ConfigurationRepository;
import com.lipalater.loan.infrastructure.system.repository.ConfigurationJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class ConfigurationRepositoryImpl implements ConfigurationRepository {

  private final ConfigurationJpaRepository configurationJpaRepository;

  @Override
  public Configuration save(Configuration configuration) {
    return configurationJpaRepository.saveAndFlush(configuration);
  }

  @Override
  public Optional<Configuration> find(Long id) {
    return configurationJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }

  @Override
  public Optional<Configuration> findByNameIgnoreCase(String name) {
    return configurationJpaRepository.findByNameIgnoreCase(name);
  }

  @Override
  public List<Configuration> findAll() {
    return configurationJpaRepository.findAll();
  }
}
