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
  @Schema(allowableValues = {"NATIONAL_ID", "MPESA", "PAY_SLIPS", "BUSINESS_CERTIFICATE",
      "ANY_OTHER_ID_TYPE"})
  private String identifierType;

  @NotBlank
  private String documentKey;

  private String description;
}
