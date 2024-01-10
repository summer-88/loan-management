package com.lipalater.loan.app.system.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.system.command.UpdateCodeValueCommand;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.system.model.Code;
import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.system.repository.CodeRepository;
import com.lipalater.loan.domain.system.repository.CodeValueRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.codevalue.PutCodeValueRequest;
import com.lipalater.loan.infrastructure.system.mapper.CodeValueMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CODE_VALUE, action = ActionName.UPDATE)
public class UpdateCodeValueCommandHandler implements
    CommandSourceHandler<UpdateCodeValueCommand, Result> {

  private final CodeValueRepository codeValueRepository;

  private final CodeValueMapper codeValueMapper;

  private final CodeRepository codeRepository;

  @Override
  public SingleResponse<Result> processCommand(UpdateCodeValueCommand command) {
    PutCodeValueRequest putCodeValueRequest = command.getPutCodeValueRequest();
    Code code = codeRepository.find(putCodeValueRequest.getCodeId()).orElse(null);
    Assert.isTrue(code != null, "code does not exist");

    CodeValue codeValue = codeValueRepository.findByLabelIgnoreCase(putCodeValueRequest.getName());

    CodeValue exist = codeValueRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory
            .notFound(EntityName.CODE_VALUE, command.getId()));
    Assert.isTrue(codeValue == null || codeValue.getId().equals(exist.getId()),
        "Code value already exists");

    CodeValue domain = codeValueMapper.putRequestToDomain(putCodeValueRequest);
    domain.setId(command.getId());

    return SingleResponse.of(
        Result.builder()
            .resourceId(codeValueRepository.save(domain).getId())
            .build());
  }
}
