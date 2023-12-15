package com.lipalater.loan.dto.loan.group;

import com.lipalater.loan.dto.shared.Command;
import com.lipalater.loan.dto.shared.Update;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductGroupSaveCmd extends Command {

  @NotNull(groups = Update.class)
  private Long id;

  @NotBlank
  @Schema(allowableValues = {"LOAN", "SAVINGS"})
  private String type;

  @NotBlank
  private String name;

  private Integer parentId;
}
