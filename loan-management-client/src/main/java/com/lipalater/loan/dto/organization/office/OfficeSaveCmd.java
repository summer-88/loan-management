package com.lipalater.loan.dto.organization.office;

import com.lipalater.loan.dto.shared.Command;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class OfficeSaveCmd extends Command {

  private Integer id;

  @Size(max = 255)
  @NotBlank
  private String name;

  private Integer parentId;
}
