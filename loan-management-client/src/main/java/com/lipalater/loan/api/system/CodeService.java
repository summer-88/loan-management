package com.lipalater.loan.api.system;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.code.CodeDTO;
import com.lipalater.loan.dto.system.code.CodeSaveCommand;

public interface CodeService {

  SingleResponse<Result> saveCode(CodeSaveCommand codeSaveCommand);

  SingleResponse<CodeDTO> retrieveCode(Long id);

  MultiResponse<CodeDTO> retrieveCodes();

  SingleResponse<Result> delete(Long id);
}
