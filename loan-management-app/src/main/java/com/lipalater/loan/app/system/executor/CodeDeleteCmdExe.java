package com.lipalater.loan.app.system.executor;

import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.system.model.Code;
import com.lipalater.loan.domain.system.repository.CodeRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.CommonDeleteCommand;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CodeDeleteCmdExe extends
    SynchronousCommandExecutor<CommonDeleteCommand, Result> {

  private final CodeRepository codeRepository;

  @Override
  public SingleResponse<Result> handler(CommonDeleteCommand cmd) {
    Code code = codeRepository.find(cmd.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CODE, cmd.getId()));
    Assert.isFalse(code.getSystemDefined(),
        "This code is system defined and cannot be modified or deleted");

    return SingleResponse.of(
        Result.builder()
            .resourceId(codeRepository.delete(cmd.getId()))
            .build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.DELETE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CODE;
  }
}
