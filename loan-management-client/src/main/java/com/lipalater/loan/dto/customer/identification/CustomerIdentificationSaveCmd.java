package com.lipalater.loan.dto.customer.identification;

import com.lipalater.loan.dto.shared.Command;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CustomerIdentificationSaveCmd extends Command {

  @NotNull
  private Long customerId;

  @NotBlank
  private String identifierType;

  @NotBlank
  private String documentKey;

  private String description;
}
