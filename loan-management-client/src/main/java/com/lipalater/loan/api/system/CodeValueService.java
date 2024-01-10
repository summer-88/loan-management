package com.lipalater.loan.api.system;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.codevalue.CodeValueDTO;
import com.lipalater.loan.dto.system.codevalue.PostCodeValueRequest;
import com.lipalater.loan.dto.system.codevalue.PutCodeValueRequest;

public interface CodeValueService {

  SingleResponse<Result> createCodeValue(PostCodeValueRequest postCodeValueRequest);

  SingleResponse<Result> updateCodeValue(Long id, PutCodeValueRequest putCodeValueRequest);

  SingleResponse<CodeValueDTO> retrieveCodeValue(Long codeValueId);

  MultiResponse<CodeValueDTO> retrieveCodeValues(Long codeId);

  MultiResponse<CodeValueDTO> retrieveCodeValuesByName(String codeName);

  SingleResponse<Result> delete(Long codeValueId);
}
