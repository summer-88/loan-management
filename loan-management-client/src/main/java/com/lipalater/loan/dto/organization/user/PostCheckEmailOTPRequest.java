package com.lipalater.loan.dto.organization.user;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostCheckEmailOTPRequest")
public class PostCheckEmailOTPRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = -4287097045009444760L;

  @NotBlank
  @Email
  private String email;

  @NotBlank
  private String otp;
}
