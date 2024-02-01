package com.lipalater.loan.web.loan;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.loan.LoanTransactionsService;
import com.lipalater.loan.api.version.ApiVersion;
import com.lipalater.loan.dto.loan.account.LoanSimpleTransactionDto;
import com.lipalater.loan.dto.loan.transaction.PostLoansLoanIdTransactionsRequest;
import com.lipalater.loan.dto.loan.transaction.PostLoansLoanIdTransactionsResponse;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Loan Transactions", description = "Capabilities include loan repayment's, interest waivers and the ability to 'adjust' an existing transaction. An 'adjustment' of a transaction is really a 'reversal' of existing transaction followed by creation of a new transaction with the provided details.")
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/loans/{loanId}/transactions")
public class LoanTransactionsController {

  private final LoanTransactionsService loanTransactionsService;

  @Operation(summary = "Retrieve a Transaction Details", description = """
      Retrieves a Transaction Details
            
      Example Request:
            
      loans/5/transactions/3
      """)
  @GetMapping("{transactionId}")
  public SingleResponse<LoanSimpleTransactionDto> retrieveTransaction(
      @PathVariable("loanId") Long loanId,
      @PathVariable("transactionId") Long transactionId) {
    return loanTransactionsService.retrieveTransaction(loanId, transactionId);
  }

  @Operation(summary = "Repayment")
  @PostMapping("repayment")
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanRepaymentTransaction(
      @PathVariable("loanId") Long loanId,
      @RequestBody @Valid PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return loanTransactionsService.executeLoanRepaymentTransaction(loanId,
        postLoansLoanIdTransactionsRequest);
  }

  @Operation(summary = "Waive Interest")
  @PostMapping("waiveInterest")
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanWaiveInterestTransaction(
      @PathVariable("loanId") Long loanId,
      @RequestBody @Valid PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return loanTransactionsService.executeLoanWaiveInterestTransaction(loanId,
        postLoansLoanIdTransactionsRequest);
  }

  @Operation(summary = "Write Off")
  @PostMapping("writeOff")
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanWriteOffTransaction(
      @PathVariable("loanId") Long loanId,
      @RequestBody @Valid PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return loanTransactionsService.executeLoanWriteOffTransaction(loanId,
        postLoansLoanIdTransactionsRequest);
  }

  @Operation(summary = "Undo Write Off")
  @PostMapping("undoWriteOff")
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanUndoWriteOffTransaction(
      @PathVariable("loanId") Long loanId,
      @RequestBody @Valid PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return loanTransactionsService.executeLoanUndoWriteOffTransaction(loanId,
        postLoansLoanIdTransactionsRequest);
  }

  @Operation(summary = "Prepay Loan")
  @PostMapping("prepayLoan")
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanPrepayLoanTransaction(
      @PathVariable("loanId") Long loanId,
      @RequestBody @Valid PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return loanTransactionsService.executeLoanPrepayLoanTransaction(loanId,
        postLoansLoanIdTransactionsRequest);
  }

  @Operation(summary = "Recovery Payment")
  @PostMapping("recoveryPayment")
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanRecoveryPaymentTransaction(
      @PathVariable("loanId") Long loanId,
      @RequestBody @Valid PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return loanTransactionsService.executeLoanRecoveryPaymentTransaction(loanId,
        postLoansLoanIdTransactionsRequest);
  }

  @Operation(summary = "Refund By Cash")
  @PostMapping("refundByCash")
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanRefundByCashTransaction(
      @PathVariable("loanId") Long loanId,
      @RequestBody @Valid PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return loanTransactionsService.executeLoanRefundByCashTransaction(loanId,
        postLoansLoanIdTransactionsRequest);
  }

  @Operation(summary = "Refund By Transfer")
  @PostMapping("foreclosure")
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanForeclosureTransaction(
      @PathVariable("loanId") Long loanId,
      @RequestBody @Valid PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return loanTransactionsService.executeLoanForeclosureTransaction(loanId,
        postLoansLoanIdTransactionsRequest);
  }

  @Operation(summary = "Retrieve Loan Transactions")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(produces = APPLICATION_JSON_VALUE)
  public MultiResponse<LoanSimpleTransactionDto> retrieveLoanTransaction(
      @PathVariable("loanId") Long loanId) {
    return loanTransactionsService.retrieveLoanTransaction(loanId);
  }
}
