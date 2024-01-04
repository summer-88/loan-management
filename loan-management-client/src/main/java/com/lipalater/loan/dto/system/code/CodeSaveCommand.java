package com.lipalater.loan.dto.system.code;

import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.Update;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CodeSaveCommand extends Command {

  @NotNull(groups = Update.class)
  private Long id;

  @NotBlank
  private String name;
}
