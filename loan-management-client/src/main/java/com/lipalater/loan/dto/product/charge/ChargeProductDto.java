package com.lipalater.loan.dto.product.charge;


import com.lipalater.loan.dto.product.loan.enums.ChargeAppliesTo;
import com.lipalater.loan.dto.product.loan.enums.ChargeCalculationType;
import com.lipalater.loan.dto.product.loan.enums.ChargePaymentMode;
import com.lipalater.loan.dto.product.loan.enums.ChargeTimeType;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChargeProductDto implements Serializable {

  @Serial
  private static final long serialVersionUID = -2455878983977742631L;

  @Schema(example = "1")
  private Long id;
  @Schema(example = "Loan Service fee")
  private String name;
  @Schema(example = "true")
  private boolean active;
  @Schema(example = "false")
  private boolean penalty;
  private String currencyCode;
  @Schema(example = "230.56")
  private BigDecimal amount;
  @Schema(example = "DISBURSEMENT")
  private ChargeTimeType chargeTimeType;
  @Schema(example = "LOAN")
  private ChargeAppliesTo chargeAppliesTo;
  @Schema(example = "FLAT")
  private ChargeCalculationType chargeCalculationType;
  @Schema(example = "REGULAR")
  private ChargePaymentMode chargePaymentMode;

}
