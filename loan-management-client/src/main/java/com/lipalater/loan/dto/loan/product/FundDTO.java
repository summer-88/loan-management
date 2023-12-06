package com.lipalater.loan.dto.loan.product;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "FundDTO")
public class FundDTO implements Serializable {

  @Serial
  private static final long serialVersionUID = 7637795742886043490L;

  @Schema(example = "1")
  private Long id;

  @Schema(example = "African Agricultural Fund")
  private String name;
}
