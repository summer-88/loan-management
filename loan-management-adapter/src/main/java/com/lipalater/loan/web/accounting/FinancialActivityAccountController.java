package com.lipalater.loan.web.accounting;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.accounting.FinancialActivityAccountService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.accounting.journal.FinancialActivityAccountAddCommand;
import com.lipalater.loan.dto.accounting.journal.FinancialActivityAccountDTO;
import com.lipalater.loan.dto.accounting.journal.FinancialActivityAccountSaveCommand;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.MultiResponse;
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

@Tag(name = "Mapping Financial Activities to Accounts", description = """
        Organization Level Financial Activities like Asset and Liability Transfer can be mapped to GL Account. Integrated accounting takes these accounts into consideration when an Account transfer is made between a savings to loan/savings account and vice-versa
        Field Descriptions
          - financialActivityId: The identifier of the Financial Activity
          - glAccountId: The identifier of a GL Account (Ledger Account) which shall be used as the default account for the selected Financial Activity
    """)
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/financialactivityaccounts")
public class FinancialActivityAccountController {

  private final FinancialActivityAccountService financialActivityAccountService;

  @Operation(summary = "Create a new Financial Activity to Accounts Mapping")
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> createFinancialActivityAccount(
      @RequestBody @Validated FinancialActivityAccountAddCommand financialActivityAccountAddCommand) {
    return financialActivityAccountService.saveFinancialActivityAccount(
        financialActivityAccountAddCommand);
  }

  @Operation(summary = "Update a Financial Activity to Account Mapping", description = "the API updates the Ledger account linked to a Financial Activity")
  @ApiResponse(responseCode = "200", description = "OK")
  @PutMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> updateFinancialActivityAccount(@RequestBody @Validated({
      Update.class}) FinancialActivityAccountSaveCommand financialActivityAccountSaveCommand) {
    return financialActivityAccountService.saveFinancialActivityAccount(
        financialActivityAccountSaveCommand);
  }

  @Operation(summary = "Retrieve a Financial Activity to Account Mapping")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<FinancialActivityAccountDTO> retrieveFinancialActivityAccount(
      @PathVariable("id") Long id) {
    return financialActivityAccountService.retrieveFinancialActivityAccount(id);
  }

  @Operation(summary = "List General Ledger Accounts")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(produces = APPLICATION_JSON_VALUE)
  public MultiResponse<FinancialActivityAccountDTO> retrieveAllFinancialActivityAccount() {
    return financialActivityAccountService.retrieveAllFinancialActivityAccount();
  }

  @Operation(summary = "Delete a Financial Activity to Account Mapping")
  @ApiResponse(responseCode = "200", description = "OK")
  @DeleteMapping(value = "/{id}")
  public SingleResponse<Result> deleteFinancialActivityAccount(@PathVariable("id") Long id) {
    return financialActivityAccountService.delete(id);
  }
}
