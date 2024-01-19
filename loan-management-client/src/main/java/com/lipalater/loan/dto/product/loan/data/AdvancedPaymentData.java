package com.lipalater.loan.dto.product.loan.data;


import com.lipalater.loan.dto.product.loan.enums.FutureInstallmentAllocationRule;
import com.lipalater.loan.dto.product.loan.enums.PaymentAllocationTransactionType;
import com.lipalater.loan.dto.product.loan.enums.PaymentAllocationType;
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

  @Schema(example = "[ \"PAST_DUE_PENALTY\", \"PAST_DUE_FEE\"]")
  private List<PaymentAllocationType> paymentAllocationOrder;

  @Schema(example = "NEXT_INSTALLMENT")
  private FutureInstallmentAllocationRule futureInstallmentAllocationRule;
}
