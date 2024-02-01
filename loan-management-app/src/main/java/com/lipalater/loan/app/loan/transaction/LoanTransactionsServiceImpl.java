package com.lipalater.loan.app.loan.transaction;

import com.lipalater.loan.api.loan.LoanTransactionsService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.loan.executor.LoanQueryExecutor;
import com.lipalater.loan.app.loan.executor.LoanTransactionQueryExecutor;
import com.lipalater.loan.app.loan.transaction.command.RepaymentLoanCommand;
import com.lipalater.loan.dto.loan.account.LoanSimpleTransactionDto;
import com.lipalater.loan.dto.loan.transaction.PostLoansLoanIdTransactionsRequest;
import com.lipalater.loan.dto.loan.transaction.PostLoansLoanIdTransactionsResponse;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.loan.mapper.LoanMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class LoanTransactionsServiceImpl implements LoanTransactionsService {

  private final LoanQueryExecutor loanQueryExecutor;

  private final LoanTransactionQueryExecutor loanTransactionQueryExecutor;

  private final LoanMapper loanMapper;

  private final SynchronousCommandProcessingService<RepaymentLoanCommand, PostLoansLoanIdTransactionsResponse> repayment;

  @Override
  @Transactional
  public MultiResponse<LoanSimpleTransactionDto> retrieveLoanTransaction(Long id) {
    return MultiResponse.of(loanMapper.getTransactions(loanQueryExecutor.find(id)));
  }

  @Override
  public SingleResponse<LoanSimpleTransactionDto> retrieveTransaction(Long loanId,
      Long transactionId) {
    return SingleResponse.of(loanMapper.getTransaction(
        loanTransactionQueryExecutor.findByLoanIdAndTransactionId(loanId, transactionId)));
  }

  @Override
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanRepaymentTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return repayment.processAndLogCommand(
        new RepaymentLoanCommand(loanId, postLoansLoanIdTransactionsRequest));
  }

  @Override
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanWaiveInterestTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return null;
  }

  @Override
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanWriteOffTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return null;
  }

  @Override
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanUndoWriteOffTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return null;
  }

  @Override
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanPrepayLoanTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return null;
  }

  @Override
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanRecoveryPaymentTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return null;
  }

  @Override
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanRefundByCashTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return null;
  }

  @Override
  public SingleResponse<PostLoansLoanIdTransactionsResponse> executeLoanForeclosureTransaction(
      Long loanId, PostLoansLoanIdTransactionsRequest postLoansLoanIdTransactionsRequest) {
    return null;
  }
}
