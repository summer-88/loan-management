package com.lipalater.loan.app.system.service;

import com.lipalater.loan.api.system.CodeValueService;
import com.lipalater.loan.app.system.executor.CodeValueDeleteCmdExe;
import com.lipalater.loan.app.system.executor.CodeValueSaveCmdExe;
import com.lipalater.loan.app.system.executor.query.CodeValueQueryExecutor;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.CommonDeleteCommand;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.codevalue.CodeValueDTO;
import com.lipalater.loan.dto.system.codevalue.CodeValueSaveCommand;
import com.lipalater.loan.infrastructure.system.mapper.CodeValueMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CodeValueServiceImpl implements CodeValueService {

  private final CodeValueSaveCmdExe codeValueSaveCmdExe;

  private final CodeValueMapper codeValueMapper;

  private final CodeValueQueryExecutor codeValueQueryExecutor;

  private final CodeValueDeleteCmdExe codeValueDeleteCmdExe;

  @Override
  public SingleResponse<Result> saveCodeValue(CodeValueSaveCommand codeValueSaveCommands) {
    return codeValueSaveCmdExe.execute(codeValueSaveCommands);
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
    return codeValueDeleteCmdExe.execute(CommonDeleteCommand.builder().id(codeValueId).build());
  }
}
