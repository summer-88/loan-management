package com.lipalater.loan.api.accounting;

import com.lipalater.loan.dto.accounting.glclosure.GLClosureDTO;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureListQry;
import com.lipalater.loan.dto.accounting.glclosure.PostGLClosureRequest;
import com.lipalater.loan.dto.accounting.glclosure.PutGLClosureRequest;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface GLClosureService {

  SingleResponse<Result> createGLClosure(PostGLClosureRequest postGLClosureRequest);

  SingleResponse<Result> updateGLClosure(Long id, PutGLClosureRequest putGLClosureRequest);

  SingleResponse<GLClosureDTO> retrieveClosure(Long id);

  PageResponse<GLClosureDTO> retrieveAllClosures(GLClosureListQry glClosureListQry);

  SingleResponse<Result> delete(Long id);
}
