package com.lipalater.loan.app.system.executor.query;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.system.model.Code;
import com.lipalater.loan.domain.system.repository.CodeRepository;
import com.lipalater.loan.dto.data.EntityName;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CodeQueryExecutor {

  private final CodeRepository codeRepository;

  public Code find(Long id) {
    return codeRepository.find(id)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CODE, id));
  }

  public List<Code> findAll() {
    return codeRepository.findAll();
  }
}
