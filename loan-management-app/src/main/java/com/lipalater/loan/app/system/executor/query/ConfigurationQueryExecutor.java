package com.lipalater.loan.app.system.executor.query;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.system.model.Configuration;
import com.lipalater.loan.domain.system.repository.ConfigurationRepository;
import com.lipalater.loan.dto.data.EntityName;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ConfigurationQueryExecutor {

  private final ConfigurationRepository configurationRepository;

  public Configuration find(Long id) {
    return configurationRepository.find(id)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CONFIGURATION, id));
  }

  public List<Configuration> findAll() {
    return configurationRepository.findAll();
  }
}
