package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.loan.account.LoanSimpleTransactionDto;
import com.lipalater.loan.dto.loan.transaction.PostLoansLoanIdTransactionsRequest;
import com.lipalater.loan.dto.loan.transaction.PostLoansLoanIdTransactionsResponse;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;

public interface LoanTransactionsService {

  MultiResponse<LoanSimpleTransactionDto> retrieveLoanTransaction(Long id);

  SingleResponse<LoanSimpleTransactionDto> retrieveTransaction(Long loanId, Long transactionId);

  SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanRepaymentTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest);

  SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanWaiveInterestTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest);

  SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanWriteOffTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest);

  SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanUndoWriteOffTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest);

  SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanPrepayLoanTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest);

  SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanRecoveryPaymentTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest);

  SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanRefundByCashTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest);

  SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanForeclosureTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest);

}
