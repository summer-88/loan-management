package com.lipalater.loan.app.accounting.handler;

import com.lipalater.loan.app.accounting.command.UpdateGLClosureCommand;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.accounting.repository.GLClosureRepository;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.accounting.glclosure.PutGLClosureRequest;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.GL_CLOSURE, action = ActionName.UPDATE)
public class UpdateGLClosureCommandHandler implements
    CommandSourceHandler<UpdateGLClosureCommand, Result> {

  private final GLClosureRepository glClosureRepository;

  @Override
  public SingleResponse<Result> processCommand(UpdateGLClosureCommand command) {
    PutGLClosureRequest putGLClosureRequest = command.getPutGLClosureRequest();

    GLClosure glClosure = glClosureRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.GL_CLOSURE, command.getId()));
    glClosure.setComments(putGLClosureRequest.getComments());

    return SingleResponse.of(
        Result.builder()
            .resourceId(glClosureRepository.save(glClosure).getId())
            .build());
  }
}
