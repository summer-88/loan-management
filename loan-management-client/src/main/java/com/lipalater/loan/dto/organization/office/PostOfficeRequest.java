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
@Schema(description = "PostOfficeRequest")
public class PostOfficeRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 2747704267824629508L;

  @NotBlank
  private String name;

  @NotNull
  private LocalDate openingDate;

  private Long parentId;
}
