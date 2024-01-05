package com.lipalater.loan.domain.system.repository;

import com.lipalater.loan.domain.shared.BaseRepository;
import com.lipalater.loan.domain.system.model.Configuration;
import java.util.List;

public interface ConfigurationRepository extends BaseRepository<Configuration, Long> {

  Configuration findByNameIgnoreCase(String name);

  List<Configuration> findAll();
}
