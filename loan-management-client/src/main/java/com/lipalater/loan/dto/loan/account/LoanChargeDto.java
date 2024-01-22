package com.lipalater.loan.dto.loan.account;


import com.lipalater.loan.dto.product.loan.enums.ChargeCalculationType;
import com.lipalater.loan.dto.product.loan.enums.ChargePaymentMode;
import com.lipalater.loan.dto.product.loan.enums.ChargeTimeType;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "LoanChargeDto")
public class LoanChargeDto implements Serializable {

  @Serial
  private static final long serialVersionUID = -6963951584217849136L;

  private String name;

  private ChargeCalculationType type;

  private BigDecimal amount;

  private ChargeTimeType chargeTimeType;

  private LocalDate dueDate;

  private ChargePaymentMode chargeType;

  private String paymentMode; // No value yet, Payment mode in page, not found

  private Boolean paid;

  private Boolean waived;

  private Boolean isPenalty;
}
