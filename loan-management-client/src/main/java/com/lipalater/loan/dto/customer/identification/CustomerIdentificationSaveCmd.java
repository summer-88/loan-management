package com.lipalater.loan.dto.customer.identification;

import com.lipalater.loan.dto.shared.Command;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CustomerIdentificationSaveCmd extends Command {

  @NotNull
  private Long customerId;

  @NotBlank
  @Schema(allowableValues = {"National Id", "MPESA", "Pay Slips", "Business Certificate",
      "Any Other Id Type"})
  private String identifierType;

  @NotBlank
  private String documentKey;

  private String description;
}
