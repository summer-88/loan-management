package com.lipalater.loan.app.system.executor;

import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.system.model.Code;
import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.system.repository.CodeRepository;
import com.lipalater.loan.domain.system.repository.CodeValueRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.codevalue.CodeValueSaveCommand;
import com.lipalater.loan.infrastructure.system.mapper.CodeValueMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CodeValueSaveCmdExe extends
    SynchronousCommandExecutor<CodeValueSaveCommand, Result> {

  private final CodeValueRepository codeValueRepository;

  private final CodeValueMapper codeValueMapper;

  private final CodeRepository codeRepository;

  @Override
  public SingleResponse<Result> handler(CodeValueSaveCommand cmd) {
    Code code = codeRepository.find(cmd.getCodeId()).orElse(null);
    Assert.isTrue(code != null, "code does not exist");

    CodeValue codeValue = codeValueRepository.findByLabelIgnoreCase(cmd.getName());

    if (cmd.getId() == null) {
      Assert.isTrue(codeValue == null, "Code value already exists");
    } else {
      CodeValue exist = codeValueRepository.find(cmd.getId())
          .orElseThrow(() -> new NotFoundException("id not found"));
      Assert.isTrue(codeValue == null || codeValue.getId().equals(exist.getId()),
          "Code value already exists");
    }

    return SingleResponse.of(
        Result.builder()
            .resourceId(codeValueRepository.save(codeValueMapper.cmdToDomain(cmd)).getId())
            .build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.CREATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.CODE_VALUE;
  }
}
