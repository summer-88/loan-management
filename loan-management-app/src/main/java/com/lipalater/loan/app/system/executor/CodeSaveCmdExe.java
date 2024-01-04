package com.lipalater.loan.app.system.executor;

import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.system.model.Code;
import com.lipalater.loan.domain.system.repository.CodeRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.code.CodeSaveCommand;
import com.lipalater.loan.infrastructure.system.mapper.CodeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CodeSaveCmdExe extends
    SynchronousCommandExecutor<CodeSaveCommand, Result> {

  private final CodeRepository codeRepository;

  private final CodeMapper codeMapper;

  @Override
  public SingleResponse<Result> handler(CodeSaveCommand cmd) {
    Code code = codeRepository.findByNameIgnoreCase(cmd.getName());

    if (cmd.getId() == null) {
      Assert.isTrue(code == null, "Code already exists");

      return SingleResponse.of(
          Result.builder()
              .resourceId(codeRepository.save(codeMapper.cmdToDomain(cmd)).getId())
              .build());
    } else {
      Code exist = codeRepository.find(cmd.getId())
          .orElseThrow(() -> new NotFoundException("id not found"));
      Assert.isTrue(code == null || code.getId().equals(exist.getId()),
          "Code already exists");
      Assert.isFalse(exist.getSystemDefined(),
          "This code is system defined and cannot be modified or deleted");
      exist.setName(cmd.getName());

      return SingleResponse.of(
          Result.builder()
              .resourceId(codeRepository.save(exist).getId())
              .build());
    }


  }

  @Override
  public ActionName getActionName() {
    return ActionName.CREATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CODE;
  }
}
