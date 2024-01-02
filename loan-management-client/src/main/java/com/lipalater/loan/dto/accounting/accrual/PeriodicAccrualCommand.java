package com.lipalater.loan.dto.accounting.accrual;

import com.lipalater.loan.dto.shared.Command;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PeriodicAccrualCommand extends Command {

  @NotBlank
  private String tillDate;
}
