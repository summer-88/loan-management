package com.lipalater.loan.dto.loan.product;

import com.lipalater.loan.dto.loan.product.enums.ChargeAppliesTo;
import com.lipalater.loan.dto.loan.product.enums.ChargeCalculationType;
import com.lipalater.loan.dto.loan.product.enums.ChargePaymentMode;
import com.lipalater.loan.dto.loan.product.enums.ChargeTimeType;
import com.lipalater.loan.dto.organization.currency.CurrencyDto;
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
  private CurrencyDto currency;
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
