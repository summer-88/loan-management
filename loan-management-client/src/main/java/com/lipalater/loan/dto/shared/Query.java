package com.lipalater.loan.dto.shared;

import com.lipalater.loan.dto.data.ActionName;
import java.io.Serial;

/**
 * Query request from Client.
 *
 * @author Tony Xia
 */
public abstract class Query extends Command {

  @Serial
  private static final long serialVersionUID = -2258015863859350116L;

  @Override
  public ActionName getActionName() {
    return ActionName.QUERY;
  }
}
