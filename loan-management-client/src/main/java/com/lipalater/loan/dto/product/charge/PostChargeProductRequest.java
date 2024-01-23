package com.lipalater.loan.dto.product.charge;


import com.lipalater.loan.dto.product.loan.enums.ChargeAppliesTo;
import com.lipalater.loan.dto.product.loan.enums.ChargeCalculationType;
import com.lipalater.loan.dto.product.loan.enums.ChargePaymentMode;
import com.lipalater.loan.dto.product.loan.enums.ChargeTimeType;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.MonthDay;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "PostChargeProductRequest")
public class PostChargeProductRequest implements Serializable {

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
  @Schema(example = "DISBURSEMENT", allowableValues = {"DISBURSEMENT", "SPECIFIED_DUE_DATE",
      "INSTALMENT_FEE", "OVERDUE_INSTALLMENT", "DISBURSEMENT_PAID_WITH_REPAYMENT",
      "LOAN_RESCHEDULING_FEE", "OVERDUE_ON_MATURITY", "LAST_INSTALLMENT_FEE",
      "DISBURSEMENT_ADDED_TO_PRINCIPAL"})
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

  @Schema(example = "1")
  private BigDecimal minCap;

  @Schema(example = "10")
  private BigDecimal maxCap;

  @Min(1)
  private Long incomeAccountId;

  @Min(1)
  private Long taxGroupId;

  private boolean enablePaymentType;

  private Long paymentTypeId;

  private MonthDay feeOnMonthDay;

  private Integer feeInterval;

  private Integer feeFrequency;

  private boolean enableFreeWithdrawal;

  private Integer freeWithdrawalFrequency;

  private Integer restartFrequency;

  private PeriodFrequencyType restartFrequencyEnum;

}
