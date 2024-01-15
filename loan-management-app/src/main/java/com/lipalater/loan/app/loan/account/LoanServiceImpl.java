package com.lipalater.loan.app.loan.account;

import com.lipalater.loan.api.loan.LoanService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.loan.account.command.CreateLoanCommand;
import com.lipalater.loan.app.loan.executor.LoanQueryExecutor;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.account.ApproveLoanRequest;
import com.lipalater.loan.dto.loan.account.DisburseLoanRequest;
import com.lipalater.loan.dto.loan.account.LoanDetailDto;
import com.lipalater.loan.dto.loan.account.LoanDto;
import com.lipalater.loan.dto.loan.account.LoanQry;
import com.lipalater.loan.dto.loan.account.PostLoansRequest;
import com.lipalater.loan.dto.loan.account.RejectLoanRequest;
import com.lipalater.loan.dto.loan.account.UndoApproveLoanRequest;
import com.lipalater.loan.dto.loan.account.UndoDisburseLoanRequest;
import com.lipalater.loan.dto.loan.account.UndoRejectLoanRequest;
import com.lipalater.loan.dto.loan.account.UndoWithdrawnByApplicantLoanRequest;
import com.lipalater.loan.dto.loan.account.WithdrawnByApplicantLoanRequest;
import com.lipalater.loan.dto.loan.product.LoanListByStatusQry;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.infrastructure.loan.mapper.LoanMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

  private final LoanQueryExecutor loanQueryExecutor;

  private final LoanMapper loanMapper;

  private final SynchronousCommandProcessingService<CreateLoanCommand, Result> create;

  @Override
  public MultiResponse<LoanDto> listByStatus(LoanListByStatusQry loanListByStatusQry) {
    return null;
  }

  @Override
  public SingleResponse<LoanDto> calculateLoanSchedule(PostLoansRequest postLoansRequest) {
    return null;
  }

  @Override
  public SingleResponse<Result> submitLoanApplication(PostLoansRequest postLoansRequest) {
    return create.processAndLogCommand(new CreateLoanCommand(postLoansRequest));
  }

  @Override
  public SingleResponse<Result> approveLoanApplication(Long id,
      ApproveLoanRequest approveLoanRequest) {
    return null;
  }

  @Override
  public SingleResponse<Result> undoApproveLoanApplication(Long id,
      UndoApproveLoanRequest undoApproveLoanRequest) {
    return null;
  }

  @Override
  public SingleResponse<Result> rejectLoanApplication(Long id,
      RejectLoanRequest rejectLoanRequest) {
    return null;
  }

  @Override
  public SingleResponse<Result> undoRejectLoanApplication(Long id,
      UndoRejectLoanRequest undoRejectLoanRequest) {
    return null;
  }

  @Override
  public SingleResponse<Result> withdrawnByApplicant(Long id,
      WithdrawnByApplicantLoanRequest withdrawnByApplicantLoanRequest) {
    return null;
  }

  @Override
  public SingleResponse<Result> undoWithdrawnByApplicant(Long id,
      UndoWithdrawnByApplicantLoanRequest undoWithdrawnByApplicantLoanRequest) {
    return null;
  }

  @Override
  public SingleResponse<Result> disburseLoan(Long id, DisburseLoanRequest disburseLoanRequest) {
    return null;
  }

  @Override
  public SingleResponse<Result> undoDisburseLoan(Long id,
      UndoDisburseLoanRequest undoDisburseLoanRequest) {
    return null;
  }

  @Override
  public PageResponse<LoanDto> retrieveLoans(LoanQry loanQry) {
    PageResponse<Loan> pageResponse = loanQueryExecutor.findAll(loanQry);
    return PageResponse.of(loanMapper.toDtoList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }

  @Override
  public SingleResponse<LoanDetailDto> retrieveLoan(Long id) {
    return SingleResponse.of(loanMapper.getLoanDetail(loanQueryExecutor.find(id)));
  }
}
