package com.lipalater.loan.app.loan.command;

import com.lipalater.loan.dto.loan.product.PostFundRequest;
import com.lipalater.loan.dto.shared.Command;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FundCreateCommand extends Command {

  @Serial
  private static final long serialVersionUID = -4948804951106100767L;

  private String name;

  public FundCreateCommand(PostFundRequest postFundRequest) {
    this.name = postFundRequest.getName();
  }

}
