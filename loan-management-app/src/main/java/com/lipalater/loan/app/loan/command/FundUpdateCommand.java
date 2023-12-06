package com.lipalater.loan.app.loan.command;

import com.lipalater.loan.dto.loan.product.PutFundRequest;
import com.lipalater.loan.dto.shared.Command;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FundUpdateCommand extends Command {

  @Serial
  private static final long serialVersionUID = -4948804951106100767L;

  private Long id;

  private String name;

  public FundUpdateCommand(Long id, PutFundRequest putFundRequest) {
    this.id = id;
    this.name = putFundRequest.getName();
  }

}
