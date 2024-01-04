package com.lipalater.loan.app.system.executor;

import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.system.repository.CodeValueRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.CommonDeleteCommand;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CodeValueDeleteCmdExe extends
    SynchronousCommandExecutor<CommonDeleteCommand, Result> {

  private final CodeValueRepository codeValueRepository;

  @Override
  public SingleResponse<Result> handler(CommonDeleteCommand cmd) {
    CodeValue codeValue = codeValueRepository.find(cmd.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CODE_VALUE, cmd.getId()));

    return SingleResponse.of(
        Result.builder()
            .resourceId(codeValueRepository.delete(codeValue.getId()))
            .build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.DELETE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CODE_VALUE;
  }
}
