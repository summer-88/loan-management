package com.lipalater.loan.dto.system.configuration;

import com.lipalater.loan.dto.shared.Command;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateConfigurationsCommand extends Command {

  @Schema(hidden = true)
  private Long id;

  @Schema(hidden = true)
  private String name;

  private Boolean enabled;

  private Long value;

  private LocalDate dateValue;

  private String stringValue;

  private String description;

  @Schema(hidden = true)
  private Boolean isTrapDoor;
}
