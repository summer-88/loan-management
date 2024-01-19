package com.lipalater.loan.app.loan.guarantor.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.guarantor.PostGuarantorRequest;
import java.io.Serial;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreateGuarantorCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = 3132063962007642006L;

  private final Long loanId;
  private final PostGuarantorRequest postGuarantorRequest;

  @Override
  public EntityName getEntityName() {
    return EntityName.GUARANTOR;
  }
}
