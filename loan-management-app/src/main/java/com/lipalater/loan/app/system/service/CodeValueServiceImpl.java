package com.lipalater.loan.app.system.service;

import com.lipalater.loan.api.system.CodeValueService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.system.command.CreateCodeValueCommand;
import com.lipalater.loan.app.system.command.DeleteCodeValueCommand;
import com.lipalater.loan.app.system.command.UpdateCodeValueCommand;
import com.lipalater.loan.app.system.executor.query.CodeValueQueryExecutor;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.codevalue.CodeValueDTO;
import com.lipalater.loan.dto.system.codevalue.PostCodeValueRequest;
import com.lipalater.loan.dto.system.codevalue.PutCodeValueRequest;
import com.lipalater.loan.infrastructure.system.mapper.CodeValueMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CodeValueServiceImpl implements CodeValueService {

  private final CodeValueMapper codeValueMapper;

  private final CodeValueQueryExecutor codeValueQueryExecutor;

  private final SynchronousCommandProcessingService<CreateCodeValueCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdateCodeValueCommand, Result> update;

  private final SynchronousCommandProcessingService<DeleteCodeValueCommand, Result> delete;

  @Override
  public SingleResponse<Result> createCodeValue(PostCodeValueRequest postCodeValueRequest) {
    return create.processAndLogCommand(
        new CreateCodeValueCommand(postCodeValueRequest));
  }

  @Override
  public SingleResponse<Result> updateCodeValue(Long id, PutCodeValueRequest putCodeValueRequest) {
    return update.processAndLogCommand(
        new UpdateCodeValueCommand(id, putCodeValueRequest));
  }

  @Override
  public SingleResponse<CodeValueDTO> retrieveCodeValue(Long codeValueId) {
    return SingleResponse.of(codeValueMapper.toDTO(codeValueQueryExecutor.find(codeValueId)));
  }

  @Override
  public MultiResponse<CodeValueDTO> retrieveCodeValues(Long codeId) {
    return MultiResponse.of(codeValueMapper.toDTOList(codeValueQueryExecutor.findByCodeId(codeId)));
  }

  @Override
  public MultiResponse<CodeValueDTO> retrieveCodeValuesByName(String codeName) {
    return MultiResponse.of(
        codeValueMapper.toDTOList(codeValueQueryExecutor.findByCodeName(codeName)));
  }

  @Override
  public SingleResponse<Result> delete(Long codeValueId) {
    return delete.processAndLogCommand(
        new DeleteCodeValueCommand(codeValueId));
  }
}
