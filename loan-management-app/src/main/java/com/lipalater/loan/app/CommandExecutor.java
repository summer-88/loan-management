package com.lipalater.loan.app;

import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.io.Serializable;

public abstract class CommandExecutor<C extends Command, R extends Serializable> {

  public SingleResponse<R> execute(C cmd) {
    SingleResponse<R> execute;
    try {
      execute = handler(cmd);
      if(execute.isSuccess()) {
        pushSuccessEvent(cmd);
      } else {
        pushFailedEvent(cmd);
      }
      return execute;
    }catch (Exception e) {
      pushErrorEvent(cmd);
      throw e;
    }
  }

  protected abstract SingleResponse<R> handler(C cmd);

  public abstract ActionName getActionName();

  public abstract EntityName getEntityName();

  protected abstract void pushErrorEvent(C cmd);

  protected abstract void pushSuccessEvent(C cmd);

  protected abstract void pushFailedEvent(C cmd);

}
