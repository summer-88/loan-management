package com.lipalater.loan.api.accounting;

import com.lipalater.loan.dto.accounting.gl.GLAccountSaveCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface GLAccountService {

  SingleResponse<Result> saveGLAccount(GLAccountSaveCommand glAccountSaveCommand);
}
