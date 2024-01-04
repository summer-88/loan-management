package com.lipalater.loan.domain.loan.account.exception;

import com.lipalater.loan.domain.exception.BaseException;
import java.math.BigDecimal;

public class InvalidAmountOfCollateralQuantity extends BaseException {

  public InvalidAmountOfCollateralQuantity(final BigDecimal quantity) {
    super("error.msg.loan.collateral.failed",
        "The collateral quantity value`" + quantity.toString() + "`"
            + "` cannot exceed the available quantity");
  }

  public InvalidAmountOfCollateralQuantity(final String defaultUserMessage, final String entity,
      final Object... defaultUserMessageArgs) {
    super("error.msg.loan." + entity, defaultUserMessage);
  }

}
