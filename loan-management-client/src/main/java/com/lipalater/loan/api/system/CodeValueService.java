package com.lipalater.loan.api.system;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.codevalue.CodeValueSaveCommand;

public interface CodeValueService {

  SingleResponse<Result> saveCodeValue(CodeValueSaveCommand codeValueSaveCommands);
}
