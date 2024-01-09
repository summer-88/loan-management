package com.lipalater.loan.app.accounting.command;

import com.lipalater.loan.app.command.shared.CreateCommand;
import com.lipalater.loan.dto.accounting.rule.PostAccountingRuleRequest;
import com.lipalater.loan.dto.data.EntityName;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateAccountingRuleCommand extends CreateCommand {

  @Serial
  private static final long serialVersionUID = 4759058324303162364L;

  private final PostAccountingRuleRequest postAccountingRuleRequest;

  public CreateAccountingRuleCommand(PostAccountingRuleRequest postAccountingRuleRequest) {
    this.postAccountingRuleRequest = postAccountingRuleRequest;
  }

  @Override
  public EntityName getEntityName() {
    return EntityName.ACCOUNTING_RULE;
  }
}
