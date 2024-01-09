package com.lipalater.loan.api.accounting;


import com.lipalater.loan.dto.accounting.glaccount.GLAccountDTO;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountListQry;
import com.lipalater.loan.dto.accounting.glaccount.PostGLAccountRequest;
import com.lipalater.loan.dto.accounting.glaccount.PutGLAccountRequest;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface GLAccountService {

  SingleResponse<Result> createGLAccount(PostGLAccountRequest postGLAccountRequest);

  SingleResponse<Result> updateGLAccount(Long id, PutGLAccountRequest putGLAccountRequest);

  SingleResponse<GLAccountDTO> retrieveAccount(Long id);

  PageResponse<GLAccountDTO> retrieveAllAccounts(GLAccountListQry glAccountListQry);

  SingleResponse<Result> delete(Long id);
}
