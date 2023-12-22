package com.lipalater.loan.app.accounting.service;

import com.lipalater.loan.api.accounting.GLClosureService;
import com.lipalater.loan.app.accounting.executor.GLClosureDeleteCmdExe;
import com.lipalater.loan.app.accounting.executor.GLClosureSaveCmdExe;
import com.lipalater.loan.app.accounting.executor.query.GLClosureQueryExecutor;
import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureDTO;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureListQry;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureSaveCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.CommonDeleteCommand;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.GLClosureMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GLClosureServiceImpl implements GLClosureService {

  private final GLClosureSaveCmdExe glClosureSaveCmdExe;

  private final GLClosureMapper glClosureMapper;

  private final GLClosureQueryExecutor glClosureQueryExecutor;

  private final GLClosureDeleteCmdExe glClosureDeleteCmdExe;

  @Override
  public SingleResponse<Result> saveGLClosure(GLClosureSaveCommand glClosureSaveCommand) {
    return glClosureSaveCmdExe.execute(glClosureSaveCommand);
  }

  @Override
  public SingleResponse<GLClosureDTO> retrieveClosure(Long id) {
    return SingleResponse.of(glClosureMapper.toDTO(glClosureQueryExecutor.find(id)));
  }

  @Override
  public PageResponse<GLClosureDTO> retrieveAllClosures(GLClosureListQry glClosureListQry) {
    PageResponse<GLClosure> pageResponse = glClosureQueryExecutor.page(glClosureListQry);

    return PageResponse.of(glClosureMapper.toDTOList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }

  @Override
  public SingleResponse<Result> delete(Long id) {
    return glClosureDeleteCmdExe.execute(CommonDeleteCommand.builder().id(id).build());
  }
}
