package com.lipalater.loan.app.system.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.system.command.UpdateCodeCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.system.model.Code;
import com.lipalater.loan.domain.system.repository.CodeRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CODE, action = ActionName.UPDATE)
public class UpdateCodeCommandHandler implements
    CommandSourceHandler<UpdateCodeCommand, Result> {

  private final CodeRepository codeRepository;

  @Override
  public SingleResponse<Result> processCommand(UpdateCodeCommand command) {
    String name = command.getPutCodeRequest().getName();
    Code code = codeRepository.findByNameIgnoreCase(name);

    Code exist = codeRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory
            .notFound(EntityName.CODE, command.getId()));
    Assert.isTrue(code == null || code.getId().equals(exist.getId()),
        "Code already exists");
    Assert.isFalse(exist.getSystemDefined(),
        "This code is system defined and cannot be modified or deleted");
    exist.setName(name);

    return SingleResponse.of(
        Result.builder()
            .resourceId(codeRepository.save(exist).getId())
            .build());
  }
}
