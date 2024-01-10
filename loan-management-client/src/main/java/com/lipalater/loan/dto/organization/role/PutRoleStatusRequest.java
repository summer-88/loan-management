package com.lipalater.loan.dto.organization.role;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PutRoleStatusRequest")
public class PutRoleStatusRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = -2771140732998415721L;

  @NotBlank
  private String status;
}
