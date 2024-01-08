package com.lipalater.loan.dto.organization.office;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.io.Serial;
import java.io.Serializable;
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

  @NotBlank
  private String openingDate;

  private Integer parentId;
}
