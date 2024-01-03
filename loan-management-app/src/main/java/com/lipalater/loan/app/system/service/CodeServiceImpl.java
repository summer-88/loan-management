package com.lipalater.loan.app.system.service;

import com.lipalater.loan.api.system.CodeService;
import com.lipalater.loan.app.system.executor.CodeDeleteCmdExe;
import com.lipalater.loan.app.system.executor.CodeSaveCmdExe;
import com.lipalater.loan.app.system.executor.query.CodeQueryExecutor;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.CommonDeleteCommand;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.code.CodeDTO;
import com.lipalater.loan.dto.system.code.CodeSaveCommand;
import com.lipalater.loan.infrastructure.system.mapper.CodeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CodeServiceImpl implements CodeService {

  private final CodeSaveCmdExe codeSaveCmdExe;

  private final CodeMapper codeMapper;

  private final CodeQueryExecutor codeQueryExecutor;

  private final CodeDeleteCmdExe codeDeleteCmdExe;

  @Override
  public SingleResponse<Result> saveCode(CodeSaveCommand codeSaveCommand) {
    return codeSaveCmdExe.execute(codeSaveCommand);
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
    return codeDeleteCmdExe.execute(CommonDeleteCommand.builder().id(id).build());
  }
}
