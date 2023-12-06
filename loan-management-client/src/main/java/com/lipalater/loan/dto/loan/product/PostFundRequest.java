package com.lipalater.loan.dto.loan.product;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostFundRequest")
public class PostFundRequest {

  @Schema(example = "African Agricultural Fund")
  public String name;
}
