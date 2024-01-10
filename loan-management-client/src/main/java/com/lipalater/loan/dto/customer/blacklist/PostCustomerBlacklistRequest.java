package com.lipalater.loan.dto.customer.blacklist;

import com.lipalater.loan.dto.customer.enums.IdentifierType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostCustomerBlacklistRequest")
public class PostCustomerBlacklistRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 688314273199805396L;

  @NotNull
  private IdentifierType identifierType;

  @NotBlank
  private String documentKey;

  private String note;

  @Schema(hidden = true)
  private Long customerId;

  @Schema(hidden = true)
  private String displayName;
}
