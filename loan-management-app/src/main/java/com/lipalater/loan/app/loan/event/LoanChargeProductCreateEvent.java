package com.lipalater.loan.app.loan.event;

import com.lipalater.loan.app.loan.command.ChargeProductCreateCommand;
import java.io.Serial;
import org.springframework.context.ApplicationEvent;

public class LoanChargeProductCreateEvent extends ApplicationEvent {

  @Serial
  private static final long serialVersionUID = 145719862815345431L;

  public LoanChargeProductCreateEvent(ChargeProductCreateCommand source) {
    super(source);
  }

}
