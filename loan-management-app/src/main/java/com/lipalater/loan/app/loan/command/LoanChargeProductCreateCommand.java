package com.lipalater.loan.app.loan.command;

import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.product.enums.ChargeAppliesTo;
import com.lipalater.loan.dto.loan.product.enums.ChargeCalculationType;
import com.lipalater.loan.dto.loan.product.enums.ChargePaymentMode;
import com.lipalater.loan.dto.loan.product.enums.ChargeTimeType;
import com.lipalater.loan.dto.shared.Command;
import java.io.Serial;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoanChargeProductCreateCommand extends Command {

  @Serial
  private static final long serialVersionUID = 7054735572254915937L;

  private String name;

  private ChargeAppliesTo chargeAppliesTo;

  private String currencyCode;

  private BigDecimal amount;

  private ChargeTimeType chargeTimeType;

  private ChargeCalculationType chargeCalculationType;

  private ChargePaymentMode chargePaymentMode;

  private boolean active;

  private boolean penalty;

  @Override
  public ActionName getActionName() {
    return ActionName.CREATE;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.LOAN_CHARGE_PRODUCT;
  }
}
