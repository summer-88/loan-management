package com.lipalater.loan.app.system.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.system.command.DeleteCodeValueCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.system.repository.CodeValueRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.CODE_VALUE, action = ActionName.DELETE)
public class DeleteCodeValueCommandHandler implements
    CommandSourceHandler<DeleteCodeValueCommand, Result> {

  private final CodeValueRepository codeValueRepository;

  @Override
  public SingleResponse<Result> processCommand(DeleteCodeValueCommand command) {
    CodeValue codeValue = codeValueRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CODE_VALUE, command.getId()));

    return SingleResponse.of(
        Result.builder()
            .resourceId(codeValueRepository.delete(codeValue.getId()))
            .build());
  }
}
