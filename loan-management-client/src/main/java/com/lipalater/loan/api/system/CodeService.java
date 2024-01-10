package com.lipalater.loan.api.system;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.code.CodeDTO;
import com.lipalater.loan.dto.system.code.PostCodeRequest;
import com.lipalater.loan.dto.system.code.PutCodeRequest;

public interface CodeService {

  SingleResponse<Result> createCode(PostCodeRequest postCodeRequest);

  SingleResponse<Result> updateCode(Long id, PutCodeRequest putCodeRequest);

  SingleResponse<CodeDTO> retrieveCode(Long id);

  MultiResponse<CodeDTO> retrieveCodes();

  SingleResponse<Result> delete(Long id);
}
