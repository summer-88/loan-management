package com.lipalater.loan.app.accounting.executor;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.accounting.repository.GLClosureRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.CommonDeleteCommand;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GLClosureDeleteCmdExe extends
    SynchronousCommandExecutor<CommonDeleteCommand, Result> {

  private final GLClosureRepository glClosureRepository;

  @Override
  public SingleResponse<Result> handler(CommonDeleteCommand cmd) {
    GLClosure glClosure = glClosureRepository.find(cmd.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.GL_CLOSURE, cmd.getId()));

    GLClosure latestGlclosure = glClosureRepository.findFirstByOfficeIdOrderByClosingDateDesc(
        glClosure.getOfficeId());
    Assert.isFalse(latestGlclosure.getClosingDate().isAfter(glClosure.getClosingDate()),
        "The latest closure for office with Id " + glClosure.getOfficeId() + " and name "
            + glClosure.getOfficeName()
            + " is on " + LocalDateTimeUtil.formatNormal(latestGlclosure.getClosingDate())
            + ", please delete this closure first");

    return SingleResponse.of(
        Result.builder()
            .resourceId(glClosureRepository.delete(cmd.getId()))
            .build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.DELETE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.GL_CLOSURE;
  }
}
