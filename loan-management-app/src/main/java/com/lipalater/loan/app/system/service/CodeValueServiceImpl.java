package com.lipalater.loan.app.system.service;

import com.lipalater.loan.api.system.CodeValueService;
import com.lipalater.loan.app.system.executor.CodeValueSaveCmdExe;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.codevalue.CodeValueSaveCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CodeValueServiceImpl implements CodeValueService {

  private final CodeValueSaveCmdExe codeValueSaveCmdExe;

  @Override
  public SingleResponse<Result> saveCodeValue(CodeValueSaveCommand codeValueSaveCommands) {
    return codeValueSaveCmdExe.execute(codeValueSaveCommands);
  }
}
