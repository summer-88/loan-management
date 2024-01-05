package com.lipalater.loan.infrastructure.system.service;

import com.lipalater.loan.domain.system.model.Configuration;
import com.lipalater.loan.domain.system.repository.ConfigurationRepository;
import com.lipalater.loan.infrastructure.system.entity.ConfigurationEntity;
import com.lipalater.loan.infrastructure.system.mapper.ConfigurationMapper;
import com.lipalater.loan.infrastructure.system.repository.ConfigurationJpaRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class ConfigurationRepositoryImpl implements ConfigurationRepository {

  private final ConfigurationJpaRepository configurationJpaRepository;

  private final ConfigurationMapper configurationMapper;

  @Override
  public Configuration save(Configuration configuration) {
    ConfigurationEntity entity = configurationMapper.toEntity(configuration);
    entity = configurationJpaRepository.save(entity);
    return configurationMapper.toDomain(entity);
  }

  @Override
  public Optional<Configuration> find(Long id) {
    return configurationJpaRepository.findById(id).map(configurationMapper::toDomain);
  }

  @Override
  public Long delete(Long id) {
    throw new UnsupportedOperationException();
  }

  @Override
  public Configuration findByNameIgnoreCase(String name) {
    return configurationJpaRepository.findByNameIgnoreCase(name).map(configurationMapper::toDomain)
        .orElse(null);
  }

  @Override
  public List<Configuration> findAll() {
    return configurationMapper.toDomainList(configurationJpaRepository.findAll());
  }
}
