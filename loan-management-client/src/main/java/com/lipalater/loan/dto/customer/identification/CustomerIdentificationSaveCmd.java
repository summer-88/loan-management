package com.lipalater.loan.dto.customer.identification;

import com.lipalater.loan.dto.customer.enums.IdentifierType;
import com.lipalater.loan.dto.shared.Command;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CustomerIdentificationSaveCmd extends Command {

  @NotNull
  private Long customerId;

  @NotNull
  private IdentifierType identifierType;

  @NotBlank
  private String documentKey;

  private String description;
}
