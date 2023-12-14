package com.lipalater.loan.app.accounting.service;

import com.lipalater.loan.api.accounting.GLAccountService;
import com.lipalater.loan.app.accounting.executor.GLAccountSaveCmdExe;
import com.lipalater.loan.dto.accounting.gl.GLAccountSaveCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GLAccountServiceImpl implements GLAccountService {

  private final GLAccountSaveCmdExe glAccountSaveCmdExe;

  @Override
  public SingleResponse<Result> saveGLAccount(GLAccountSaveCommand glAccountSaveCommand) {
    return glAccountSaveCmdExe.execute(glAccountSaveCommand);
  }
}
