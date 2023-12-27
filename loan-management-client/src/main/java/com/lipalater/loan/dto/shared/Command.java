package com.lipalater.loan.dto.shared;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;


public abstract class Command implements Serializable {

  @Serial
  private static final long serialVersionUID = 5066160917047313490L;

  @Schema(hidden = true)
  String transactionNo;

  @JsonIgnore
  @Schema(hidden = true)
  public ActionName getActionName() {
    return ActionName.CREATE;
  }

  @JsonIgnore
  @Schema(hidden = true)
  public EntityName getEntityName() {
    return EntityName.FUND;
  }

}
