package com.lipalater.loan.app.accounting.command;

import com.lipalater.loan.app.command.shared.DeleteCommand;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeleteAccountingRuleCommand extends DeleteCommand {

  @Serial
  private static final long serialVersionUID = -8015042497738103626L;

  public DeleteAccountingRuleCommand(Long id) {
    super(id);
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.ACCOUNTING_RULE;
  }
}
