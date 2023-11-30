package com.lipalater.loan.dto.loan;

import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.Update;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductGroupSaveCmd extends Command {

  @NotNull(groups = Update.class)
  private Integer id;

  @NotBlank
  // @ValidEnumValue(enumClass = GroupType.class)
  private String type;

  @NotBlank
  private String name;

  private Integer parentId;
}
