package com.lipalater.loan.dto.organization.user;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(name = "PostAuthenticationRequest", description = "DTO for storing a user's credentials.")
public class PostAuthenticationRequest {

  @NotBlank
  @Size(min = 1, max = 50)
  @Schema(description = "The email of the user to be authenticated.", example = "admin@lipalater.com")
  private String username;

  @NotBlank
  @Size(min = 4, max = 100)
  @Schema(description = "The password of the user to be authenticated.", example = "P@ssw0rd")
  private String password;

  @Schema(description = "Whether the user's session should be remembered.", example = "true")
  private boolean rememberMe;

}
