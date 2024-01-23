package com.lipalater.loan.dto.loan.account;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class ChargePaymentDTO {

  private final Long chargeId;
  private final BigDecimal amount;
  private final Long loanChargeId;
}
