package com.lipalater.loan.dto.organization.user;

import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.Update;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserSaveCmd extends Command {

  @NotNull(groups = Update.class)
  private Integer id;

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
  private Integer officeId;

  @Min(1)
  private Integer staffId;

  @NotBlank
  private String roleIds;
}
