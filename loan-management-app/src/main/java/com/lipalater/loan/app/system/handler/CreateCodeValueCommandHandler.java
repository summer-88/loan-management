package com.lipalater.loan.app.system.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.system.command.CreateCodeValueCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.system.model.Code;
import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.system.repository.CodeRepository;
import com.lipalater.loan.domain.system.repository.CodeValueRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.codevalue.PostCodeValueRequest;
import com.lipalater.loan.infrastructure.system.mapper.CodeValueMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CODE_VALUE, action = ActionName.CREATE)
public class CreateCodeValueCommandHandler implements
    CommandSourceHandler<CreateCodeValueCommand, Result> {

  private final CodeValueRepository codeValueRepository;

  private final CodeValueMapper codeValueMapper;

  private final CodeRepository codeRepository;

  @Override
  public SingleResponse<Result> processCommand(CreateCodeValueCommand command) {
    PostCodeValueRequest postCodeRequest = command.getPostCodeValueRequest();
    Code code = codeRepository.find(postCodeRequest.getCodeId()).orElse(null);
    Assert.isTrue(code != null, "code does not exist");

    CodeValue codeValue = codeValueRepository.findByLabelIgnoreCase(postCodeRequest.getName());

    Assert.isTrue(codeValue == null, "Code value already exists");

    return SingleResponse.of(
        Result.builder()
            .resourceId(
                codeValueRepository.save(codeValueMapper.postRequestToDomain(postCodeRequest))
                    .getId())
            .build());
  }
}
