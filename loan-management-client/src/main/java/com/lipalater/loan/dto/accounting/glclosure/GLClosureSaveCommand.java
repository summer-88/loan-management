package com.lipalater.loan.dto.accounting.glclosure;

import com.lipalater.loan.dto.shared.Add;
import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.Update;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GLClosureSaveCommand extends Command {

  @NotNull(groups = Update.class)
  private Long id;

  @NotNull(groups = Add.class)
  private Long officeId;

  @NotBlank(groups = Add.class)
  private String closingDate;

  private String comments;
}
