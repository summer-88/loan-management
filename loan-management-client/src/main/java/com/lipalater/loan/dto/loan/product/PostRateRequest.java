package com.lipalater.loan.dto.loan.product;

import com.lipalater.loan.dto.loan.product.enums.RateAppliesTo;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostRateRequest")
public class PostRateRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = -8810431230403021353L;

  @Schema(example = "some name")
  private String name;
  @Schema(example = "20")
  private BigDecimal percentage;
  @Schema(example = "LOAN")
  private RateAppliesTo productApply;
  @Schema(example = "false")
  private boolean active;
}
