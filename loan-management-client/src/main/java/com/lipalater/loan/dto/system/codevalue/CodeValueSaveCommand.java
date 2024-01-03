package com.lipalater.loan.dto.system.codevalue;

import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.Update;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CodeValueSaveCommand extends Command {

  @NotNull(groups = Update.class)
  private Long id;

  @NotNull
  private Long codeId;

  @NotBlank
  private String name;

  private String description;

  private Integer position;

  private Boolean isActive;

  private Boolean isDefault;
}
