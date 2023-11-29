package com.lipalater.loan.dto.organization.role;

import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.Update;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RoleSaveCmd extends Command {

  @NotNull(groups = Update.class)
  private Integer id;

  @NotBlank
  private String name;

  @NotBlank
  private String description;
}
