package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import java.math.BigDecimal;

public class InvalidAmountOfCollaterals extends BaseException {

  public InvalidAmountOfCollaterals(final BigDecimal amount) {
    super("error.msg.loan.collateral.failed",
        "The total collateral value`" + amount.toString() + "`"
            + "` should be greater than or equal to the loan amount");
  }

  public InvalidAmountOfCollaterals(final String defaultUserMessage, final String entity,
      final Object... defaultUserMessageArgs) {
    super("error.msg.loan." + entity, defaultUserMessage);
  }
}
