package com.lipalater.loan.app.loan.account;

import com.lipalater.loan.api.loan.LoanService;
import com.lipalater.loan.app.command.service.SynchronousCommandProcessingService;
import com.lipalater.loan.app.loan.account.assembler.LoanAssembler;
import com.lipalater.loan.app.loan.account.command.ApproveLoanCommand;
import com.lipalater.loan.app.loan.account.command.CreateLoanCommand;
import com.lipalater.loan.app.loan.account.command.DisburseLoanCommand;
import com.lipalater.loan.app.loan.account.command.RejectLoanCommand;
import com.lipalater.loan.app.loan.account.command.UndoApprovalLoanCommand;
import com.lipalater.loan.app.loan.account.command.UndoDisbursalLoanCommand;
import com.lipalater.loan.app.loan.account.command.UndoRejectLoanCommand;
import com.lipalater.loan.app.loan.account.command.UndoWithdrawLoanCommand;
import com.lipalater.loan.app.loan.account.command.WithdrawLoanCommand;
import com.lipalater.loan.app.loan.executor.GuarantorQueryExecutor;
import com.lipalater.loan.app.loan.executor.LoanQueryExecutor;
import com.lipalater.loan.app.loan.executor.NoteQueryExecutor;
import com.lipalater.loan.app.system.executor.AuditQueryExecutor;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.loan.account.data.HolidayDetailDTO;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.model.LoanApplicationTerms;
import com.lipalater.loan.domain.loan.account.model.LoanCharge;
import com.lipalater.loan.domain.loan.account.model.LoanDisbursementDetails;
import com.lipalater.loan.domain.loan.account.model.LoanScheduleModel;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.domain.loan.service.FindDomainService;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.account.ApproveLoanRequest;
import com.lipalater.loan.dto.loan.account.DisburseLoanRequest;
import com.lipalater.loan.dto.loan.account.LoanDetailDto;
import com.lipalater.loan.dto.loan.account.LoanDetailInfoDto;
import com.lipalater.loan.dto.loan.account.LoanGuarantorDto;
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
import com.lipalater.loan.dto.loan.enums.NoteType;
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.audit.AuditDto;
import com.lipalater.loan.infrastructure.loan.mapper.LoanMapper;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

  private final LoanQueryExecutor loanQueryExecutor;

  private final LoanMapper loanMapper;

  private final SynchronousCommandProcessingService<CreateLoanCommand, Result> create;
  private final SynchronousCommandProcessingService<ApproveLoanCommand, Result> approve;
  private final SynchronousCommandProcessingService<UndoApprovalLoanCommand, Result> undoApprove;
  private final SynchronousCommandProcessingService<RejectLoanCommand, Result> reject;
  private final SynchronousCommandProcessingService<UndoRejectLoanCommand, Result> undoReject;
  private final SynchronousCommandProcessingService<WithdrawLoanCommand, Result> withdrawnByApplicant;
  private final SynchronousCommandProcessingService<UndoWithdrawLoanCommand, Result> undoWithdrawnByApplicant;
  private final SynchronousCommandProcessingService<DisburseLoanCommand, Result> disburse;
  private final SynchronousCommandProcessingService<UndoDisbursalLoanCommand, Result> undoDisburse;

  private final AuditQueryExecutor auditQueryExecutor;

  private final LoanAssembler loanAssembler;

  private final FindDomainService findDomainService;

  private final NoteQueryExecutor noteQueryExecutor;

  private final GuarantorQueryExecutor guarantorQueryExecutor;

  @Override
  @Transactional
  public SingleResponse<LoanScheduleData> calculateLoanSchedule(PostLoansRequest postLoansRequest) {
    Long productId = postLoansRequest.getProductId();
    LoanProduct loanProduct = findDomainService.findLoanProductByIdIfProvided(
        productId);
    Customer customer = findDomainService.findCustomerByIdIfProvided(
        postLoansRequest.getCustomerId());
    LoanApplicationTerms loanApplicationTerms = loanAssembler.assembleLoanApplicationTermsFrom(
        postLoansRequest, loanProduct);
    List<LoanDisbursementDetails> disbursementDetails = loanAssembler.fetchDisbursementDetails(
        postLoansRequest.getDisbursementData());
    Set<LoanCharge> loanCharges = loanAssembler.fetchLoanCharges(postLoansRequest, loanProduct,
        disbursementDetails);
    HolidayDetailDTO holidayDetailDTO = loanAssembler.fetchHolidayDetailDTO(
        customer.getOffice().getId(), postLoansRequest.getExpectedDisbursementDate());
    LoanScheduleModel loanScheduleModel = loanAssembler.assembleLoanScheduleFrom(
        loanApplicationTerms,
        holidayDetailDTO, loanCharges);
    return SingleResponse.of(loanScheduleModel.toData());
  }

  @Override
  @Transactional
  public SingleResponse<Result> submitLoanApplication(PostLoansRequest postLoansRequest) {
    return create.processAndLogCommand(new CreateLoanCommand(postLoansRequest));
  }

  @Override
  @Transactional
  public SingleResponse<Result> approveLoanApplication(Long id,
      ApproveLoanRequest approveLoanRequest) {
    return approve.processAndLogCommand(new ApproveLoanCommand(id, approveLoanRequest));
  }

  @Override
  @Transactional
  public SingleResponse<Result> undoApprovalLoanApplication(Long id,
      UndoApprovalLoanRequest undoApprovalLoanRequest) {
    return undoApprove.processAndLogCommand(
        new UndoApprovalLoanCommand(id, undoApprovalLoanRequest));
  }

  @Override
  @Transactional
  public SingleResponse<Result> rejectLoanApplication(Long id,
      RejectLoanRequest rejectLoanRequest) {
    return reject.processAndLogCommand(new RejectLoanCommand(id, rejectLoanRequest));
  }

  @Override
  @Transactional
  public SingleResponse<Result> undoRejectLoanApplication(Long id,
      UndoRejectLoanRequest undoRejectLoanRequest) {
    return undoReject.processAndLogCommand(new UndoRejectLoanCommand(id, undoRejectLoanRequest));
  }

  @Override
  @Transactional
  public SingleResponse<Result> withdrawnByApplicant(Long id,
      WithdrawnByApplicantLoanRequest withdrawnByApplicantLoanRequest) {
    return withdrawnByApplicant
        .processAndLogCommand(new WithdrawLoanCommand(id, withdrawnByApplicantLoanRequest));
  }

  @Transactional
  @Override
  public SingleResponse<Result> undoWithdrawnByApplicant(Long id,
      UndoWithdrawnByApplicantLoanRequest undoWithdrawnByApplicantLoanRequest) {
    return undoWithdrawnByApplicant
        .processAndLogCommand(new UndoWithdrawLoanCommand(id, undoWithdrawnByApplicantLoanRequest));
  }

  @Transactional
  @Override
  public SingleResponse<Result> disburseLoan(Long id, DisburseLoanRequest disburseLoanRequest) {
    return disburse.processAndLogCommand(new DisburseLoanCommand(id, disburseLoanRequest));
  }

  @Transactional
  @Override
  public SingleResponse<Result> undoDisbursalLoan(Long id,
      UndoDisbursalLoanRequest undoDisbursalLoanRequest) {
    return undoDisburse.processAndLogCommand(
        new UndoDisbursalLoanCommand(id, undoDisbursalLoanRequest));
  }

  @Override
  @Transactional
  public PageResponse<LoanSimpleDto> retrieveLoans(LoanQry loanQry) {
    PageResponse<Loan> pageResponse = loanQueryExecutor.findAll(loanQry);
    return PageResponse.of(loanMapper.toDtoList(pageResponse.getData()),
        pageResponse.getTotalCount(), pageResponse.getPageSize(), pageResponse.getPageIndex());
  }

  @Transactional
  @Override
  public SingleResponse<LoanDetailDto> retrieveLoan(Long id) {
    return SingleResponse.of(loanMapper.getLoanDetail(loanQueryExecutor.find(id)));
  }

  @Transactional
  @Override
  public SingleResponse<LoanInfoDto> retrieveLoanInfo(Long id) {
    return SingleResponse.of(loanMapper.toInfoDto(loanQueryExecutor.find(id)));
  }

  @Override
  @Transactional
  public SingleResponse<LoanSummaryInfoDto> retrieveLoanSummary(Long id) {
    return SingleResponse.of(loanMapper.getSummary(loanQueryExecutor.find(id)));
  }

  @Override
  @Transactional
  public SingleResponse<LoanDetailInfoDto> retrieveLoanDetail(Long id) {
    return SingleResponse.of(loanMapper.getDetail(loanQueryExecutor.find(id)));
  }

  @Override
  @Transactional
  public SingleResponse<LoanRepaymentScheduleDto> retrieveLoanReschedulePayment(Long id) {
    return SingleResponse.of(loanMapper.getRepaymentSchedule(loanQueryExecutor.find(id)));
  }

  @Override
  @Transactional
  public MultiResponse<LoanSimpleTransactionDto> retrieveLoanTransaction(Long id) {
    return MultiResponse.of(loanMapper.getTransactions(loanQueryExecutor.find(id)));
  }

  @Override
  @Transactional
  public MultiResponse<AuditDto> retrieveLoanAudit(Long id) {
    return MultiResponse.of(
        auditQueryExecutor.findByLoanIdAndEntityName(id, EntityName.LOAN).stream().map(a -> {
          AuditDto auditDto = new AuditDto();
          auditDto.setLoanId(id);
          auditDto.setEntityName(EntityName.LOAN);
          auditDto.setActionName(a.getActionName());
          auditDto.setDate(LocalDate.ofInstant(a.getMadeOn(), ZoneId.systemDefault()));
          return auditDto;
        }).toList());
  }

  @Override
  public MultiResponse<LoanNoteDto> retrieveLoanNote(Long id) {
    List<String> noteTypes = new ArrayList<>();
    noteTypes.add(NoteType.LOAN.name());
    noteTypes.add(NoteType.LOAN_TRANSACTION.name());
    return MultiResponse.of(
        noteQueryExecutor.findByLoanIdAndNoteTypeInOrderByCreatedAtDesc(id, noteTypes));
  }

  @Override
  public MultiResponse<LoanGuarantorDto> retrieveLoanGuarantor(Long id) {
    return MultiResponse.of(guarantorQueryExecutor.findByLoanId(id));
  }
}
