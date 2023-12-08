package com.lipalater.loan.app;

import com.lipalater.loan.app.authentication.CustomUser;
import com.lipalater.loan.app.authentication.RequestDetail;
import com.lipalater.loan.app.authentication.SecurityUtils;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.io.Serializable;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class CommandExecutor<C extends Command, R extends Serializable> {

  public SingleResponse<R> execute(C cmd) {
    CustomUser currentUser = SecurityUtils.getCurrentUser();
    RequestDetail requestDetail = SecurityUtils.getRequestDetail();
    log.info("User {} executed {} on {} request detail {}",
        currentUser, getActionName(), getEntityName(),
        requestDetail);
    SingleResponse<R> execute;
    try {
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
