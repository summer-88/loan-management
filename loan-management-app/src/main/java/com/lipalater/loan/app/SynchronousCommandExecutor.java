package com.lipalater.loan.app;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lipalater.loan.app.authentication.CustomUser;
import com.lipalater.loan.app.authentication.RequestDetail;
import com.lipalater.loan.app.authentication.SecurityUtils;
import com.lipalater.loan.domain.system.model.Audit;
import com.lipalater.loan.domain.system.repository.AuditRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.CommandProcessingResultType;
import jakarta.annotation.Resource;
import java.io.Serializable;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class SynchronousCommandExecutor<C extends Command, R extends Serializable> implements
    CommandExecutor<C, SingleResponse<R>> {

  @Resource
  private AuditRepository auditRepository;
  @Resource
  private ObjectMapper objectMapper;

  public SingleResponse<R> execute(C cmd) {
    SingleResponse<R> execute;
    try {
      CustomUser currentUser = SecurityUtils.getCurrentUser();
      RequestDetail requestDetail = SecurityUtils.getRequestDetail();
      Audit audit = new Audit();
      audit.setGlobalUniqueNo(cmd.getTransactionNo());
      audit.setActionName(getActionName());
      audit.setEntityName(getEntityName());
      audit.setCommandAsJson(objectMapper.writeValueAsString(cmd));
      audit.setProcessingResult(CommandProcessingResultType.UNDER_PROCESSING);
      audit.setMakerIp();
      audit.setMakerId(currentUser.getId());
      audit.setMadeOn();
      audit.setResponseAt();
      audit.setUrl();
      audit.setCustomerId();
      audit.setLoanId();
      audit.setOfficeId();
      audit.setOriginChannel();
      auditRepository.save(audit);
      execute = handler(cmd);
      if (execute.isSuccess()) {
        pushSuccessEvent(cmd);
      } else {
        pushFailedEvent(cmd);
      }
      return execute;
    } catch (Exception e) {
      pushErrorEvent(cmd);
      throw e;
    }
  }

  public abstract SingleResponse<R> handler(C cmd);

  public abstract ActionName getActionName();

  public abstract EntityName getEntityName();

  protected void pushErrorEvent(C cmd) {
  }

  protected void pushSuccessEvent(C cmd) {
  }

  protected void pushFailedEvent(C cmd) {
  }

}
