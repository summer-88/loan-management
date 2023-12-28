package com.lipalater.loan.app.loan.executor.query;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.model.Fund;
import com.lipalater.loan.domain.loan.repository.FundRepository;
import com.lipalater.loan.dto.data.EntityName;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FundQueryExecutor {

  private final FundRepository fundRepository;

  public List<Fund> list() {
    return fundRepository.findAll();
  }

  public Fund find(Long id) {
    return fundRepository.find(id)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.FUND, id));
  }

}
