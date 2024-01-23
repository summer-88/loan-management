package com.lipalater.loan.dto.loan.rate;

import com.lipalater.loan.dto.product.loan.enums.RateAppliesTo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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

  @NotBlank
  @Schema(example = "some name")
  private String name;
  @NotNull
  @Schema(example = "20")
  private BigDecimal percentage;
  @NotNull
  @Schema(example = "LOAN")
  private RateAppliesTo productApply;
  @NotNull
  @Schema(example = "false")
  private boolean active;
}
