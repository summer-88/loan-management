package com.lipalater.loan.dto.organization.user;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostUserRequest")
public class PostUserRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = -4287097045009444760L;

  @Size(max = 255)
  @NotBlank
  private String userName;

  @Size(max = 255)
  @NotBlank
  private String firstName;

  @Size(max = 255)
  @NotBlank
  private String lastName;

  @Size(max = 255)
  @Email
  @NotBlank
  private String email;

  @Size(max = 255)
  private String password;

  @Min(1)
  @NotNull
  private Long officeId;

  @Min(1)
  private Long staffId;

  @NotBlank
  private String roleIds;
}
