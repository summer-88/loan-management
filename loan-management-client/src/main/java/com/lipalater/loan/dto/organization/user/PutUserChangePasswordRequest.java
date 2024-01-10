package com.lipalater.loan.dto.organization.user;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PutUserChangePasswordRequest")
public class PutUserChangePasswordRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = -3854079431163285671L;

  @NotBlank
  private String email;

  @NotBlank
  private String password;

  @NotBlank
  private String confirmPassword;
}
