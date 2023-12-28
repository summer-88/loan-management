package com.lipalater.loan.app.accounting.executor;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.lipalater.loan.app.SynchronousCommandExecutor;
import com.lipalater.loan.domain.accounting.model.GLClosure;
import com.lipalater.loan.domain.accounting.repository.GLClosureRepository;
import com.lipalater.loan.domain.exception.Assert;
import com.lipalater.loan.domain.exception.NotFoundException;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.organisation.repository.OfficeRepository;
import com.lipalater.loan.dto.accounting.glclosure.GLClosureSaveCommand;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.accounting.mapper.GLClosureMapper;
import java.util.Date;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GLClosureSaveCmdExe extends SynchronousCommandExecutor<GLClosureSaveCommand, Result> {

  private final GLClosureRepository glClosureRepository;

  private final OfficeRepository officeRepository;

  private final GLClosureMapper glClosureMapper;

  @Override
  public SingleResponse<Result> handler(GLClosureSaveCommand cmd) {
    GLClosure glClosure;
    if (cmd.getId() == null) {
      Office office = officeRepository.find(cmd.getOfficeId()).orElse(null);
      Assert.isTrue(office != null, "office does not exist");
      Assert.isFalse(DateUtil.parseDate(cmd.getClosingDate()).after(new Date()),
          "Accounting closures cannot be made for a future date");
      GLClosure newestGLClosure = glClosureRepository.findFirstByOfficeIdOrderByClosingDateDesc(
          cmd.getOfficeId());
      if (newestGLClosure != null) {
        Assert.isFalse(newestGLClosure.getClosingDate()
                .isAfter(LocalDateTimeUtil.parseDate(cmd.getClosingDate())),
            "Accounting closures cannot be made for a date before the last closure");
      }
      glClosure = glClosureMapper.cmdToDomain(cmd);
    } else {
      glClosure = glClosureRepository.find(cmd.getId())
          .orElseThrow(() -> new NotFoundException("GLClosure not found"));
      glClosure.setComments(cmd.getComments());
    }

    return SingleResponse.of(
        Result.builder()
            .resourceId(glClosureRepository.save(glClosure).getId())
            .build());
  }

  @Override
  public ActionName getActionName() {
    return ActionName.CREATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.GL_CLOSURE;
  }
}
