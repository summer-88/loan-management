package com.lipalater.loan.dto.data;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChargeData {
  @Schema(example = "1")
  private Long id;
}
