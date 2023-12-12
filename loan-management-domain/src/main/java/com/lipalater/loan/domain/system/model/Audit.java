package com.lipalater.loan.domain.system.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.system.CommandProcessingResultType;
import java.io.Serial;
import java.time.Instant;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class Audit extends BaseModel implements Entity<Audit, Long> {

  @Serial
  private static final long serialVersionUID = 3255430886288117995L;

  private String globalUniqueNo;

  private ActionName actionName;

  private EntityName entityName;

  private Integer resourceId;

  private String commandAsJson;

  private CommandProcessingResultType processingResult;

  private String makerIp;

  private Integer makerId;

  private Instant madeOn;

  private Instant responseAt;

  private String url;

  private Integer customerId;

  private Integer loanId;

  private Integer officeId;

  private String originChannel;

  @Override
  public Long id() {
    return getId();
  }
}
