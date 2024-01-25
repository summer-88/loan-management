package com.lipalater.loan.api.loan;

import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.account.ApproveLoanRequest;
import com.lipalater.loan.dto.loan.account.DisburseLoanRequest;
import com.lipalater.loan.dto.loan.account.LoanDetailDto;
import com.lipalater.loan.dto.loan.account.LoanDetailInfoDto;
import com.lipalater.loan.dto.loan.account.LoanInfoDto;
import com.lipalater.loan.dto.loan.account.LoanNoteDto;
import com.lipalater.loan.dto.loan.account.LoanQry;
import com.lipalater.loan.dto.loan.account.LoanRepaymentScheduleDto;
import com.lipalater.loan.dto.loan.account.LoanSimpleDto;
import com.lipalater.loan.dto.loan.account.LoanSimpleTransactionDto;
import com.lipalater.loan.dto.loan.account.LoanSummaryInfoDto;
import com.lipalater.loan.dto.loan.account.PostLoansRequest;
import com.lipalater.loan.dto.loan.account.RejectLoanRequest;
import com.lipalater.loan.dto.loan.account.UndoApprovalLoanRequest;
import com.lipalater.loan.dto.loan.account.UndoDisbursalLoanRequest;
import com.lipalater.loan.dto.loan.account.UndoRejectLoanRequest;
import com.lipalater.loan.dto.loan.account.UndoWithdrawnByApplicantLoanRequest;
import com.lipalater.loan.dto.loan.account.WithdrawnByApplicantLoanRequest;
import com.lipalater.loan.dto.loan.account.data.LoanScheduleData;
import com.lipalater.loan.dto.product.loan.LoanListByStatusQry;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.audit.AuditDto;

public interface LoanService {

  MultiResponse<LoanSimpleDto> listByStatus(LoanListByStatusQry loanListByStatusQry);

  SingleResponse<LoanScheduleData> calculateLoanSchedule(PostLoansRequest postLoansRequest);

  SingleResponse<Result> submitLoanApplication(PostLoansRequest postLoansRequest);

  SingleResponse<Result> approveLoanApplication(Long id, ApproveLoanRequest approveLoanRequest);

  SingleResponse<Result> undoApprovalLoanApplication(Long id,
      UndoApprovalLoanRequest undoApprovalLoanRequest);

  SingleResponse<Result> rejectLoanApplication(Long id, RejectLoanRequest rejectLoanRequest);

  SingleResponse<Result> undoRejectLoanApplication(Long id,
      UndoRejectLoanRequest undoRejectLoanRequest);

  SingleResponse<Result> withdrawnByApplicant(Long id,
      WithdrawnByApplicantLoanRequest withdrawnByApplicantLoanRequest);

  SingleResponse<Result> undoWithdrawnByApplicant(Long id,
      UndoWithdrawnByApplicantLoanRequest undoWithdrawnByApplicantLoanRequest);

  SingleResponse<Result> disburseLoan(Long id, DisburseLoanRequest disburseLoanRequest);

  SingleResponse<Result> undoDisbursalLoan(Long id,
      UndoDisbursalLoanRequest undoDisbursalLoanRequest);

  PageResponse<LoanSimpleDto> retrieveLoans(LoanQry loanQry);

  SingleResponse<LoanDetailDto> retrieveLoan(Long id);

  SingleResponse<LoanInfoDto> retrieveLoanInfo(Long id);

  SingleResponse<LoanSummaryInfoDto> retrieveLoanSummary(Long id);

  SingleResponse<LoanDetailInfoDto> retrieveLoanDetail(Long id);

  SingleResponse<LoanRepaymentScheduleDto> retrieveLoanReschedulePayment(Long id);

  MultiResponse<LoanSimpleTransactionDto> retrieveLoanTransaction(Long id);

  MultiResponse<AuditDto> retrieveLoanAudit(Long id);

  MultiResponse<LoanNoteDto> retrieveLoanNote(Long id);
}
