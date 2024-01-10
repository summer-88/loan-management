package com.lipalater.loan.dto.system.configuration;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PutConfigurationRequest")
public class PutConfigurationRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = -2782051798532021090L;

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
