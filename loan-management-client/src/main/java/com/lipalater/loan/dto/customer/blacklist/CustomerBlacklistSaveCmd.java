package com.lipalater.loan.dto.customer.blacklist;

import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.Update;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CustomerBlacklistSaveCmd extends Command {

  @NotNull(groups = Update.class)
  private Long id;

  @NotBlank
  @Schema(allowableValues = {"National Id", "MPESA", "Pay Slips", "Business Certificate",
      "Any Other Id Type"})
  private String identifierType;

  @NotBlank
  private String documentKey;

  private String note;

  @Schema(hidden = true)
  private Long customerId;

  @Schema(hidden = true)
  private String displayName;
}
