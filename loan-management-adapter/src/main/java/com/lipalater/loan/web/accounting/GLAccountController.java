package com.lipalater.loan.web.accounting;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.accounting.GLAccountService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountAddCommand;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountDTO;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountListQry;
import com.lipalater.loan.dto.accounting.glaccount.GLAccountSaveCommand;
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

@Tag(name = "General Ledger Account", description =
    "Ledger accounts represent an Individual account within an Organizations Chart Of Accounts(COA) and are assigned a name and unique number by which they can be identified. \n"
        + "All transactions relating to a company's assets, liabilities, owners' equity, revenue and expenses are recorded against these accounts")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/glaccounts")
public class GLAccountController {

  private final GLAccountService glAccountService;

  @Operation(summary = "Create a General Ledger Account", description = """
      Note: You may optionally create Hierarchical Chart of Accounts by using the "parentId" property of an Account
      """)
  @ApiResponse(responseCode = "200", description = "OK")
  @PostMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> createGLAccount(
      @RequestBody @Validated GLAccountAddCommand glAccountAddCommand) {
    return glAccountService.saveGLAccount(glAccountAddCommand);
  }

  @Operation(summary = "Update a General Ledger Account")
  @ApiResponse(responseCode = "200", description = "OK")
  @PutMapping(produces = APPLICATION_JSON_VALUE, consumes = APPLICATION_JSON_VALUE)
  public SingleResponse<Result> updateGLAccount(@RequestBody @Validated({
      Update.class}) GLAccountSaveCommand glAccountSaveCommand) {
    return glAccountService.saveGLAccount(glAccountSaveCommand);
  }

  @Operation(summary = "Retrieve a General Ledger Account")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<GLAccountDTO> retrieveAccount(@PathVariable("id") Long id) {
    return glAccountService.retrieveAccount(id);
  }

  @Operation(summary = "List General Ledger Accounts")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(produces = APPLICATION_JSON_VALUE)
  public MultiResponse<GLAccountDTO> retrieveAllAccounts(GLAccountListQry glAccountListQry) {
    return glAccountService.retrieveAllAccounts(glAccountListQry);
  }

  @Operation(summary = "Delete an general ledger account")
  @ApiResponse(responseCode = "200", description = "OK")
  @DeleteMapping(value = "/{id}")
  public SingleResponse<Result> deleteGLAccount(@PathVariable("id") Long id) {
    return glAccountService.delete(id);
  }
}
