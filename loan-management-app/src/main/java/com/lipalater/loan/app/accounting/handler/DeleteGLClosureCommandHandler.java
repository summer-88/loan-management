package com.lipalater.loan.app.accounting.handler;

import cn.hutool.core.date.LocalDateTimeUtil;
import com.lipalater.loan.app.accounting.command.DeleteGLClosureCommand;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.accounting.repository.GLClosureRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.GL_CLOSURE, action = ActionName.DELETE)
public class DeleteGLClosureCommandHandler implements
    CommandSourceHandler<DeleteGLClosureCommand, Result> {

  private final GLClosureRepository glClosureRepository;

  @Override
  public SingleResponse<Result> processCommand(DeleteGLClosureCommand command) {
    GLClosure glClosure = glClosureRepository.find(command.getId())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.GL_CLOSURE, command.getId()));

    GLClosure latestGlclosure = glClosureRepository.findFirstByOfficeIdOrderByClosingDateDesc(
        glClosure.getOffice().getId());
    Assert.isFalse(latestGlclosure.getClosingDate().isAfter(glClosure.getClosingDate()),
        "The latest closure for office with Id " + glClosure.getOffice().getId() + " and name "
            + glClosure.getOffice().getName()
            + " is on " + LocalDateTimeUtil.formatNormal(latestGlclosure.getClosingDate())
            + ", please delete this closure first");

    return SingleResponse.of(
        Result.builder()
            .resourceId(glClosureRepository.delete(command.getId()))
            .build());
  }
}
