package com.lipalater.loan.dto.loan.paymenttype;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostPaymentTypeRequest")
public class PostPaymentTypeRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 4099282934937923577L;

  @NotBlank
  private String name;

  private String description;

  @NotNull
  private Boolean isCashPayment;

  @NotNull
  private Integer position;
}
