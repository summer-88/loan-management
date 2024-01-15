package com.lipalater.loan.dto.system.audit;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "AuditDto")
public class AuditDto implements Serializable {

  @Serial
  private static final long serialVersionUID = 5245512662589313119L;

  
}
