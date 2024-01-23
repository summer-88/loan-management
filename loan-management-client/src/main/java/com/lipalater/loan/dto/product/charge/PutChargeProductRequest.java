package com.lipalater.loan.dto.product.charge;


import com.lipalater.loan.dto.product.loan.enums.ChargeAppliesTo;
import com.lipalater.loan.dto.product.loan.enums.ChargeCalculationType;
import com.lipalater.loan.dto.product.loan.enums.ChargePaymentMode;
import com.lipalater.loan.dto.product.loan.enums.ChargeTimeType;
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
@Schema(description = "PutChargeProductRequest")
public class PutChargeProductRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 6117878716906672753L;

  @NotBlank
  @Schema(example = "Loan Service fee")
  private String name;

  @NotNull
  @Schema(example = "LOAN")
  private ChargeAppliesTo chargeAppliesTo;

  @NotBlank
  @Schema(example = "USD")
  private String currencyCode;

  @NotNull
  @Schema(example = "230.56")
  private BigDecimal amount;

  @NotNull
  @Schema(example = "DISBURSEMENT")
  private ChargeTimeType chargeTimeType;

  @NotNull
  @Schema(example = "FLAT")
  private ChargeCalculationType chargeCalculationType;

  @NotNull
  @Schema(example = "REGULAR")
  private ChargePaymentMode chargePaymentMode;

  @Schema(example = "true")
  private boolean active;

  @Schema(example = "false")
  private boolean penalty;

}
