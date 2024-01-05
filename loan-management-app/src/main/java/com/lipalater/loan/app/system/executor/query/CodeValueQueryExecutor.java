package com.lipalater.loan.app.system.executor.query;

import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.system.repository.CodeValueRepository;
import com.lipalater.loan.dto.data.EntityName;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CodeValueQueryExecutor {

  private final CodeValueRepository codeValueRepository;

  public CodeValue find(Long id) {
    return codeValueRepository.find(id)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CODE_VALUE, id));
  }

  public List<CodeValue> findByCodeId(Long codeId) {
    return codeValueRepository.findByCodeId(codeId);
  }

  public List<CodeValue> findByCodeName(String codeName) {
    return codeValueRepository.findByCodeName(codeName);
  }
}
