package com.lipalater.loan.app;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lipalater.loan.app.authentication.SecurityUtils;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.domain.system.model.Audit;
import com.lipalater.loan.domain.system.repository.AuditRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.CommandProcessingResultType;
import jakarta.annotation.Resource;
import java.io.Serializable;
import java.time.Instant;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class SynchronousCommandExecutor<C extends Command, R extends Serializable> implements
    CommandExecutor<C, SingleResponse<R>> {

  @Resource
  private AuditRepository auditRepository;
  @Resource
  private CurrencyRepository currencyRepository;
  @Resource
  private ObjectMapper objectMapper;

  public SingleResponse<R> execute(C cmd) {
    SingleResponse<R> execute;
    Audit audit = new Audit();
    try {
      audit.setActionName(getActionName());
      audit.setEntityName(getEntityName());
      audit.setCommandAsJson(objectMapper.writeValueAsString(cmd));
      audit.setProcessingResult(CommandProcessingResultType.UNDER_PROCESSING);
      Optional.ofNullable(SecurityUtils.getRequestDetail()).ifPresent(requestDetail -> {
        audit.setMakerIp(requestDetail.getRemoteAddr());
        audit.setUrl(requestDetail.getServletPath());
      });
      Optional.ofNullable(SecurityUtils.getCurrentUser())
          .ifPresent(customUser -> audit.setMakerId(customUser.getId()));
      audit.setMadeOn(Instant.now());
      audit.setOriginChannel("WEB");
      auditRepository.save(audit);
      execute = handler(cmd);
      if (execute.isSuccess()) {
        pushSuccessEvent(cmd);
      } else {
        pushFailedEvent(cmd);
      }
      audit.setProcessingResult(CommandProcessingResultType.PROCESSED);
      audit.setResponseAt(Instant.now());
      auditRepository.save(audit);
      return execute;
    } catch (Exception e) {
      log.error(
          "Error executing entityName: " + getEntityName() + ", actionName: " + getActionName(), e);
      audit.setProcessingResult(CommandProcessingResultType.ERROR);
      audit.setResponseAt(Instant.now());
      auditRepository.save(audit);
      pushErrorEvent(cmd);
      return SingleResponse.failure("500", e.getMessage());
    }
  }

  protected Currency getCurrency(String currencyCode) {
    return currencyRepository.findByCode(currencyCode).orElseThrow(() -> ExceptionFactory
        .notFound(EntityName.CURRENCY, currencyCode));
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
