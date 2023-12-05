package com.lipalater.loan.dto.shared;

import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IdCmd extends Command {

  @NotNull
  private Long id;
}
