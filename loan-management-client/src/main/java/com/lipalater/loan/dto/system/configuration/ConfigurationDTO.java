package com.lipalater.loan.dto.system.configuration;

import com.lipalater.loan.dto.shared.DTO;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConfigurationDTO extends DTO {

  private String name;

  private Boolean enabled;

  private Long value;

  private LocalDate dateValue;

  private String stringValue;

  private String description;

  private Boolean isTrapDoor;
}
