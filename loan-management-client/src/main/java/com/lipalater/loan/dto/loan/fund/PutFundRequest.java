package com.lipalater.loan.dto.loan.fund;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PutFundRequest")
public class PutFundRequest {

  @NotBlank
  @Schema(example = "African Agricultural Fund")
  public String name;
}
