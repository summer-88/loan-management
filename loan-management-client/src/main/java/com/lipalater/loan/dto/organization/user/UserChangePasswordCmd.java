package com.lipalater.loan.dto.organization.user;

import com.lipalater.loan.dto.shared.Command;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserChangePasswordCmd extends Command {

  @NotBlank
  private String email;

  @NotBlank
  private String password;

  @NotBlank
  private String confirmPassword;
}
