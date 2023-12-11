package com.lipalater.loan.dto.loan.paymenttype;

import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.Update;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentTypeSaveCmd extends Command {

  @NotNull(groups = Update.class)
  private Long id;

  @NotBlank
  private String name;

  private String description;

  @NotNull
  private Boolean isCashPayment;

  @NotNull
  private Integer position;
}
