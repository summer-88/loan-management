package com.lipalater.loan.app.accounting.handler;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.lipalater.loan.app.accounting.command.CreateGLClosureCommand;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.accounting.repository.GLClosureRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.accounting.glclosure.PostGLClosureRequest;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.GLClosureMapper;
import java.util.Date;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.GL_CLOSURE, action = ActionName.CREATE)
public class CreateGLClosureCommandHandler implements
    CommandSourceHandler<CreateGLClosureCommand, Result> {

  private final GLClosureRepository glClosureRepository;

  private final OfficeRepository officeRepository;

  private final GLClosureMapper glClosureMapper;

  @Override
  public SingleResponse<Result> processCommand(CreateGLClosureCommand command) {
    PostGLClosureRequest postGLClosureRequest = command.getPostGLClosureRequest();

    Office office = officeRepository.find(postGLClosureRequest.getOfficeId()).orElse(null);
    Assert.isTrue(office != null, "office does not exist");
    Assert.isFalse(DateUtil.parseDate(postGLClosureRequest.getClosingDate()).after(new Date()),
        "Accounting closures cannot be made for a future date");
    GLClosure newestGLClosure = glClosureRepository.findFirstByOfficeIdOrderByClosingDateDesc(
        postGLClosureRequest.getOfficeId());
    if (newestGLClosure != null) {
      Assert.isFalse(newestGLClosure.getClosingDate()
              .isAfter(LocalDateTimeUtil.parseDate(postGLClosureRequest.getClosingDate())),
          "Accounting closures cannot be made for a date before the last closure");
    }
    GLClosure glClosure = glClosureMapper.postRequestToDomain(postGLClosureRequest);
    return SingleResponse.of(
        Result.builder()
            .resourceId(glClosureRepository.save(glClosure).getId())
            .build());
  }
}
