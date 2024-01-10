package com.lipalater.loan.app.system.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.system.command.CreateCodeCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.system.model.Code;
import com.lipalater.loan.domain.system.repository.CodeRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.system.mapper.CodeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CODE, action = ActionName.CREATE)
public class CreateCodeCommandHandler implements
    CommandSourceHandler<CreateCodeCommand, Result> {

  private final CodeRepository codeRepository;

  private final CodeMapper codeMapper;

  @Override
  public SingleResponse<Result> processCommand(CreateCodeCommand command) {
    String name = command.getPostCodeRequest().getName();
    Code code = codeRepository.findByNameIgnoreCase(name);

    Assert.isTrue(code == null, "Code already exists");

    return SingleResponse.of(
        Result.builder()
            .resourceId(
                codeRepository.save(codeMapper.postRequestToDomain(command.getPostCodeRequest()))
                    .getId())
            .build());
  }
}
