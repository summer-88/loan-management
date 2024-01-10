package com.lipalater.loan.dto.customer.identification;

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
@Schema(description = "PostCustomerIdentificationRequest")
public class PostCustomerIdentificationRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = -7712217018930592817L;

  @NotNull
  private Long customerId;

  @NotNull
  private IdentifierType identifierType;

  @NotBlank
  private String documentKey;

  private String description;
}
