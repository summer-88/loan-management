package com.lipalater.loan.dto.organization.office;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PutOfficeRequest")
public class PutOfficeRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 682109658742160612L;

  @NotBlank
  private String name;

  @NotNull
  private LocalDate openingDate;

  private Integer parentId;
}

