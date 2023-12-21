package com.lipalater.loan.web.accounting;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.accounting.AccountingRuleService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.accounting.rule.AccountingRuleAddCommand;
import com.lipalater.loan.dto.accounting.rule.AccountingRuleDTO;
import com.lipalater.loan.dto.accounting.rule.AccountingRuleSaveCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.PageQuery;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.shared.Update;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Accounting Rules", description = """
    It is a typical scenario in MFI's that non-accountants pass journal entries on a regular basis. For example, a branch office might deposit their entire cash at hand to their Bank account at the end of a working day. The branch office users might not understand enough accounting to determine which account needs to be credited and which account needs to be debited for this transaction.
        
    Enter accounting rules, an abstraction on top of manual Journal entries for enabling simpler data entry. An accounting rule can define any of the following abstractions:
        
    1. A Simple journal entry where both the credit and debit account have been preselected.
    2. A Simple journal entry where either the credit or debit accounts have been limited to a pre-selected list of accounts (e.g., Debit account should be one of "Bank of America" or "JP Morgan," and the credit account should be "Cash").
    3. A Compound journal entry where multiple debits and/or multiple credits may be made amongst a set of preselected list of accounts (e.g., Credit account should be either "Bank Of America" or "Cash," and the debit account can be "Employee Salary" and/or "Miscellaneous Expenses").
    4. An accounting rule can also be optionally associated with a branch, so that only a particular Branch's users have access to the rule.
    """)
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/accountingrules")
public class AccountingRuleController {

  private final AccountingRuleService accountingRuleService;

  @Operation(summary = "Create/Define a Accounting rule", description = """
      Define a new Accounting rule
      """)
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> createAccountingRule(
      @RequestBody @Validated AccountingRuleAddCommand accountingRuleAddCommand) {
    return accountingRuleService.saveAccountingRule(accountingRuleAddCommand);
  }

  @Operation(summary = "Update a Accounting Rule")
  @ApiResponse(responseCode = "200", description = "OK")
  @PutMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> updateAccountingRule(@RequestBody @Validated({
      Update.class}) AccountingRuleSaveCommand accountingRuleSaveCommand) {
    return accountingRuleService.saveAccountingRule(accountingRuleSaveCommand);
  }

  @Operation(summary = "Returns the details of a defined Accounting rule")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<AccountingRuleDTO> retrieveAccountingRule(@PathVariable("id") Long id) {
    return accountingRuleService.retrieveAccountingRule(id);
  }

  @Operation(summary = "Retrieve Accounting Rules")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(produces = APPLICATION_JSON_VALUE)
  public PageResponse<AccountingRuleDTO> retrieveAllAccountingRules(PageQuery pageQuery) {
    return accountingRuleService.retrieveAllAccountingRules(pageQuery);
  }

  @Operation(summary = "Delete a Accounting Rule")
  @ApiResponse(responseCode = "200", description = "OK")
  @DeleteMapping(value = "/{id}")
  public SingleResponse<Result> deleteAccountingRule(@PathVariable("id") Long id) {
    return accountingRuleService.delete(id);
  }
}
