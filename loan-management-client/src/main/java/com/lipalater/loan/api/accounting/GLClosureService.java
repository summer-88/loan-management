package com.lipalater.loan.api.accounting;

import com.lipalater.loan.dto.accounting.glclosure.GLClosureDTO;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureListQry;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureSaveCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface GLClosureService {

  SingleResponse<Result> saveGLClosure(GLClosureSaveCommand glClosureSaveCommand);

  SingleResponse<GLClosureDTO> retrieveClosure(Long id);

  MultiResponse<GLClosureDTO> retrieveAllClosures(GLClosureListQry glClosureListQry);

  SingleResponse<Result> delete(Long id);
}
