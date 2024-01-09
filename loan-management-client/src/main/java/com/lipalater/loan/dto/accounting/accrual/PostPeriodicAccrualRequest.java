package com.lipalater.loan.dto.accounting.accrual;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostPeriodicAccrualCommand")
public class PostPeriodicAccrualRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 5132265681867451325L;

  @NotBlank
  private String tillDate;
}
