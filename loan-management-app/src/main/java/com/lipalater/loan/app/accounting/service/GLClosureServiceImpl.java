package com.lipalater.loan.app.accounting.service;

import com.lipalater.loan.api.accounting.GLClosureService;
import com.lipalater.loan.app.accounting.command.CreateGLClosureCommand;
import com.lipalater.loan.app.accounting.command.DeleteGLClosureCommand;
import com.lipalater.loan.app.accounting.command.UpdateGLClosureCommand;
import com.lipalater.loan.app.accounting.executor.GLClosureDeleteCmdExe;
import com.lipalater.loan.app.accounting.executor.query.GLClosureQueryExecutor;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureDTO;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureListQry;
import com.lipalater.loan.dto.accounting.glclosure.PostGLClosureRequest;
import com.lipalater.loan.dto.accounting.glclosure.PutGLClosureRequest;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.GLClosureMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GLClosureServiceImpl implements GLClosureService {

  private final GLClosureMapper glClosureMapper;

  private final GLClosureQueryExecutor glClosureQueryExecutor;

  private final GLClosureDeleteCmdExe glClosureDeleteCmdExe;

  private final SynchronousCommandProcessingService<CreateGLClosureCommand, Result> create;

  private final SynchronousCommandProcessingService<UpdateGLClosureCommand, Result> update;

  private final SynchronousCommandProcessingService<DeleteGLClosureCommand, Result> delete;

  @Override
  public SingleResponse<Result> createGLClosure(PostGLClosureRequest postGLClosureRequest) {
    return create.processAndLogCommand(
        new CreateGLClosureCommand(postGLClosureRequest));
  }

  @Override
  public SingleResponse<Result> updateGLClosure(Long id, PutGLClosureRequest putGLClosureRequest) {
    return update.processAndLogCommand(
        new UpdateGLClosureCommand(id, putGLClosureRequest));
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
    return delete.processAndLogCommand(
        new DeleteGLClosureCommand(id));
  }
}
