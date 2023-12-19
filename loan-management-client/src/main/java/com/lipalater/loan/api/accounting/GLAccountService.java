package com.lipalater.loan.api.accounting;


import com.lipalater.loan.dto.accounting.glaccount.GLAccountDTO;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountListQry;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountSaveCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface GLAccountService {

  SingleResponse<Result> saveGLAccount(GLAccountSaveCommand glAccountSaveCommand);

  SingleResponse<GLAccountDTO> retrieveAccount(Long id);

  MultiResponse<GLAccountDTO> retrieveAllAccounts(GLAccountListQry glAccountListQry);

  SingleResponse<Result> delete(Long id);
}
