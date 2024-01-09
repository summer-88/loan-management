package com.lipalater.loan.app.accounting.command;

import com.lipalater.loan.app.command.shared.UpdateCommand;
import com.lipalater.loan.dto.accounting.rule.PutAccountingRuleRequest;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateAccountingRuleCommand extends UpdateCommand {

  @Serial
  private static final long serialVersionUID = -5422769055881386045L;

  private final PutAccountingRuleRequest putAccountingRuleRequest;

  public UpdateAccountingRuleCommand(Long id, PutAccountingRuleRequest putAccountingRuleRequest) {
    super(id);
    this.putAccountingRuleRequest = putAccountingRuleRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.ACCOUNTING_RULE;
  }
}
