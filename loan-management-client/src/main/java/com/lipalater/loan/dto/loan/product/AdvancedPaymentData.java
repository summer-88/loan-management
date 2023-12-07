package com.lipalater.loan.dto.loan.product;

import com.lipalater.loan.dto.loan.product.enums.FutureInstallmentAllocationRule;
import com.lipalater.loan.dto.loan.product.enums.PaymentAllocationTransactionType;
import com.lipalater.loan.dto.loan.product.enums.PaymentAllocationType;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "AdvancedPaymentData")
public class AdvancedPaymentData implements Serializable {

  @Serial
  private static final long serialVersionUID = 1714109555380914926L;

  @Schema(example = "DEFAULT")
  private PaymentAllocationTransactionType transactionType;

  @Schema(example = "[{\"paymentAllocationRule\": \"PAST_DUE_PENALTY\", \"order\": 1}]")
  private List<PaymentAllocationOrder> paymentAllocationOrder;

  @Schema(example = "NEXT_INSTALLMENT")
  private FutureInstallmentAllocationRule futureInstallmentAllocationRule;

  @Getter
  @Setter
  public static class PaymentAllocationOrder implements Serializable {

    @Serial
    private static final long serialVersionUID = 4712116022635530750L;

    @Schema(example = "PAST_DUE_PENALTY")
    private PaymentAllocationType paymentAllocationRule;

    @Schema(example = "1")
    private Integer order;
  }
}
