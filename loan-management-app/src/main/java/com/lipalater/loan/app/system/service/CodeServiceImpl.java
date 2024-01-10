package com.lipalater.loan.app.system.service;

import com.lipalater.loan.api.system.CodeService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.system.command.CreateCodeCommand;
import com.lipalater.loan.app.system.command.DeleteCodeCommand;
import com.lipalater.loan.app.system.command.UpdateCodeCommand;
import com.lipalater.loan.app.system.executor.query.CodeQueryExecutor;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.code.CodeDTO;
import com.lipalater.loan.dto.system.code.PostCodeRequest;
import com.lipalater.loan.dto.system.code.PutCodeRequest;
import com.lipalater.loan.infrastructure.system.mapper.CodeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CodeServiceImpl implements CodeService {

  private final CodeMapper codeMapper;

  private final CodeQueryExecutor codeQueryExecutor;

  private final SynchronousCommandProcessingService<CreateCodeCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdateCodeCommand, Result> update;

  private final SynchronousCommandProcessingService<DeleteCodeCommand, Result> delete;

  @Override
  public SingleResponse<Result> createCode(PostCodeRequest postCodeRequest) {
    return create.processAndLogCommand(
        new CreateCodeCommand(postCodeRequest));
  }

  @Override
  public SingleResponse<Result> updateCode(Long id, PutCodeRequest putCodeRequest) {
    return update.processAndLogCommand(
        new UpdateCodeCommand(id, putCodeRequest));
  }

  @Override
  public SingleResponse<CodeDTO> retrieveCode(Long id) {
    return SingleResponse.of(codeMapper.toDTO(codeQueryExecutor.find(id)));
  }

  @Override
  public MultiResponse<CodeDTO> retrieveCodes() {
    return MultiResponse.of(codeMapper.toDTOList(codeQueryExecutor.findAll()));
  }

  @Override
  public SingleResponse<Result> delete(Long id) {
    return delete.processAndLogCommand(
        new DeleteCodeCommand(id));
  }
}
