package com.lipalater.loan.app.loan.event;

import com.lipalater.loan.app.product.charge.command.CreateChargeProductCommand;
import java.io.Serial;
import org.springframework.context.ApplicationEvent;

public class LoanChargeProductCreateEvent extends ApplicationEvent {

  @Serial
  private static final long serialVersionUID = 145719862815345431L;

  public LoanChargeProductCreateEvent(CreateChargeProductCommand source) {
    super(source);
  }

}
