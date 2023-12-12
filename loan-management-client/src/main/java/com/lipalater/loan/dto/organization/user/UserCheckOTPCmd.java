package com.lipalater.loan.dto.organization.user;

import com.lipalater.loan.dto.shared.Command;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserCheckOTPCmd extends Command {

  @NotBlank
  @Email
  private String email;

  @NotBlank
  private String otp;
}
