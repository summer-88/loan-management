package com.lipalater.loan.app.organisation.command;

import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.shared.Command;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CheckEmailOTPCommand extends Command {

  @Serial
  private static final long serialVersionUID = 271126287174893416L;

  private final String otp;

  private final String email;

  public CheckEmailOTPCommand(String email, String otp) {
    this.email = email;
    this.otp = otp;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.OFFICE;
  }

  @Override
  public ActionName getActionName() {
    return ActionName.CHECK_EMAIL_OTP;
  }
}
