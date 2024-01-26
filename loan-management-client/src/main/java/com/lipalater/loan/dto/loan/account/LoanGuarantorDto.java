package com.lipalater.loan.dto.loan.account;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "LoanGuarantorDto")
public class LoanGuarantorDto implements Serializable {

  @Serial
  private static final long serialVersionUID = -3176213225023440369L;

  private Long id;

  private String name;

  private String guarantorType;
}
