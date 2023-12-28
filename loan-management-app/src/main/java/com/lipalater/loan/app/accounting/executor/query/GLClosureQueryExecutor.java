package com.lipalater.loan.app.accounting.executor.query;

import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.accounting.repository.GLClosureRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureListQry;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.PageResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GLClosureQueryExecutor {

  private final GLClosureRepository glClosureRepository;

  public GLClosure find(Long id) {
    return glClosureRepository.find(id)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.GL_CLOSURE, id));
  }

  public List<GLClosure> list(GLClosureListQry glClosureListQry) {
    return glClosureRepository.findAll(glClosureListQry);
  }

  public PageResponse<GLClosure> page(GLClosureListQry glClosureListQry) {
    return glClosureRepository.getPage(glClosureListQry);
  }
}
