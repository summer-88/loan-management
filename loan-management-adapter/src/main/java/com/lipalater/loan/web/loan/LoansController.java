package com.lipalater.loan.web.loan;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

import com.lipalater.loan.api.loan.LoanService;
import com.lipalater.loan.api.version.ApiVersion;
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
import com.lipalater.loan.dto.shared.MultiResponse;
import com.lipalater.loan.dto.shared.PageResponse;
import com.lipalater.loan.dto.shared.SingleResponse;
import com.lipalater.loan.dto.system.audit.AuditDto;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Tag(name = "Loans", description = """
    The API concept of loans models the loan application process and the loan contract/monitoring process.
    Field Descriptions
    accountNo
    The account no. associated with this loan. Is auto generated if not provided at loan application creation time.
    externalId
    A place to put an external reference for this loan e.g. The ID another system uses.
    If provided, it must be unique.
    fundId
    Optional: For associating a loan with a given fund.
    loanOfficerId
    Optional: For associating a loan with a given staff member who is a loan officer.
    loanPurposeId
    Optional: For marking a loan with a given loan purpose option. Loan purposes are configurable and can be setup by system admin through code/code values screens.
    principal
    The loan amount to be disbursed to through loan.
    loanTermFrequency
    The length of loan term
    Used like: loanTermFrequency loanTermFrequencyType
    e.g. 12 Months
    loanTermFrequencyType
    The loan term period to use. Used like: loanTermFrequency loanTermFrequencyType
    e.g. 12 Months Example Values: 0=Days, 1=Weeks, 2=Months, 3=Years
    numberOfRepayments
    Number of installments to repay.
    Used like: numberOfRepayments Every repaymentEvery repaymentFrequencyType
    e.g. 10 (repayments) Every 12 Weeks
    repaymentEvery
    Used like: numberOfRepayments Every repaymentEvery repaymentFrequencyType
    e.g. 10 (repayments) Every 12 Weeks
    repaymentFrequencyType
    Used like: numberOfRepayments Every repaymentEvery repaymentFrequencyType
    e.g. 10 (repayments) Every 12 Weeks
    Example Values: 0=Days, 1=Weeks, 2=Months
    interestRatePerPeriod
    Interest Rate.
    Used like: interestRatePerPeriod % interestRateFrequencyType - interestType
    e.g. 12.0000% Per year - Declining Balance
    interestRateFrequencyType
    Used like: interestRatePerPeriod% interestRateFrequencyType - interestType
    e.g. 12.0000% Per year - Declining Balance
    Example Values: 2=Per month, 3=Per year
    graceOnPrincipalPayment
    Optional: Integer - represents the number of repayment periods that grace should apply to the principal component of a repayment period.
    graceOnInterestPayment
    Optional: Integer - represents the number of repayment periods that grace should apply to the interest component of a repayment period. Interest is still calculated but offset to later repayment periods.
    graceOnInterestCharged
    Optional: Integer - represents the number of repayment periods that should be interest-free.
    graceOnArrearsAgeing
    Optional: Integer - Used in Arrears calculation to only take into account loans that are more than graceOnArrearsAgeing days overdue.
    interestChargedFromDate
    Optional: Date - The date from with interest is to start being charged.
    expectedDisbursementDate
    The proposed disbursement date of the loan so a proposed repayment schedule can be provided.
    submittedOnDate
    The date the loan application was submitted by applicant.
    linkAccountId
    The Savings Account id for linking with loan account for payments.
    amortizationType
    Example Values: 0=Equal principle payments, 1=Equal installments
    interestType
    Used like: interestRatePerPeriod% interestRateFrequencyType - interestType
    e.g. 12.0000% Per year - Declining Balance
    Example Values: 0=Declining Balance, 1=Flat
    interestCalculationPeriodType
    Example Values: 0=Daily, 1=Same as repayment period
    allowPartialPeriodInterestCalculation
    This value will be supported along with interestCalculationPeriodType as Same as repayment period to calculate interest for partial periods. Example: Interest charged from is 5th of April , Principal is 10000 and interest is 1% per month then the interest will be (10000 * 1%)* (25/30) , it calculates for the month first then calculates exact periods between start date and end date(can be a decimal)
    inArrearsTolerance
    The amount that can be 'waived' at end of all loan payments because it is too small to worry about.
    This is also the tolerance amount assessed when determining if a loan is in arrears.
    transactionProcessingStrategyCode
    An enumeration that indicates the type of transaction processing strategy to be used. This relates to functionality that is also known as Payment Application Logic.
    A number of out of the box approaches exist, some are custom to specific MFIs, some are more general and indicate the order in which payments are processed.
    Refer to the Payment Application Logic / Transaction Processing Strategy section in the appendix for more detailed overview of each available payment application logic provided out of the box.
    List of current approaches:
    4 = RBI (India)
    5 = Principal Interest Penalties Fees Order
    6 = Interest Principal Penalties Fees Order
    7 = Early Payment Strategy
    loanType
    To represent different type of loans.
    At present there are three type of loans are supported.
    Available loan types:
    individual: Loan given to individual member
    group: Loan given to group as a whole
    jlg: Joint liability group loan given to members in a group on individual basis. JLG loan can be given to one or more members in a group.
    recalculationRestFrequencyDate
    Specifies rest frequency start date for interest recalculation. This date must be before or equal to disbursement date
    recalculationCompoundingFrequencyDate
    Specifies compounding frequency start date for interest recalculation. This date must be equal to disbursement date
    """)
@RestController
@RequiredArgsConstructor
@ApiVersion("1")
@RequestMapping(value = "/loans")
public class LoansController {

  private final LoanService loanService;

  @Operation(summary = "Calculate loan repayment schedule", description = "Returns the loan schedule for a given loan application.")
  @PostMapping(value = "/calculateLoanSchedule")
  public SingleResponse<LoanScheduleData> calculateLoanSchedule(
      @RequestBody @Valid PostLoansRequest postLoansRequest) {
    return loanService.calculateLoanSchedule(postLoansRequest);
  }

  @Operation(summary = "Submit a new Loan Application", description = "Submits a loan application for processing.")
  @PostMapping
  public SingleResponse<Result> submitLoanApplication(
      @RequestBody @Valid PostLoansRequest postLoansRequest) {
    return loanService.submitLoanApplication(postLoansRequest);
  }

  @Operation(summary = "Approve a Loan Application", description = "Approves a loan application.")
  @PutMapping(value = "/{id}/approve")
  public SingleResponse<Result> approveLoanApplication(@PathVariable("id") Long id,
      @RequestBody @Valid ApproveLoanRequest approveLoanRequest) {
    return loanService.approveLoanApplication(id, approveLoanRequest);
  }

  @Operation(summary = "Undo Approval a Loan Application", description = "Undo Approval a loan application.")
  @PutMapping(value = "/{id}/undoApproval")
  public SingleResponse<Result> undoApprovalLoanApplication(@PathVariable("id") Long id,
      @RequestBody @Valid UndoApprovalLoanRequest undoApprovalLoanRequest) {
    return loanService.undoApprovalLoanApplication(id, undoApprovalLoanRequest);
  }

  @Operation(summary = "Reject a Loan Application", description = "Rejects a loan application.")
  @PutMapping(value = "/{id}/reject")
  public SingleResponse<Result> rejectLoanApplication(@PathVariable("id") Long id,
      @RequestBody @Valid RejectLoanRequest rejectLoanRequest) {
    return loanService.rejectLoanApplication(id, rejectLoanRequest);
  }

  @Operation(summary = "Undo Reject a Loan Application", description = "Undo Rejects a loan application.")
  @PutMapping(value = "/{id}/undoReject")
  public SingleResponse<Result> undoRejectLoanApplication(@PathVariable("id") Long id,
      @RequestBody @Valid UndoRejectLoanRequest undoRejectLoanRequest) {
    return loanService.undoRejectLoanApplication(id, undoRejectLoanRequest);
  }

  @Operation(summary = "Withdrawn By Applicant a Loan Application", description = "Withdrawn By Applicant a loan application.")
  @PutMapping(value = "/{id}/withdrawnByApplicant")
  public SingleResponse<Result> withdrawnByApplicant(@PathVariable("id") Long id,
      @RequestBody @Valid WithdrawnByApplicantLoanRequest withdrawnByApplicantLoanRequest) {
    return loanService.withdrawnByApplicant(id, withdrawnByApplicantLoanRequest);
  }

  @Operation(summary = "Undo Withdrawn By Applicant a Loan Application", description = "Undo Withdrawn By Applicant a loan application.")
  @PutMapping(value = "/{id}/undoWithdrawnByApplicant")
  public SingleResponse<Result> undoWithdrawnByApplicant(@PathVariable("id") Long id,
      @RequestBody @Valid UndoWithdrawnByApplicantLoanRequest undoWithdrawnByApplicantLoanRequest) {
    return loanService.undoWithdrawnByApplicant(id, undoWithdrawnByApplicantLoanRequest);
  }

  @Operation(summary = "Disburse a Loan", description = "Disburses a loan.")
  @PutMapping(value = "/{id}/disburse")
  public SingleResponse<Result> disburseLoan(@PathVariable("id") Long id,
      @RequestBody @Valid DisburseLoanRequest disburseLoanRequest) {
    return loanService.disburseLoan(id, disburseLoanRequest);
  }

  @Operation(summary = "Undo Disbursal a Loan", description = "Undo Disbursal a loan.")
  @PutMapping(value = "/{id}/undoDisbursal")
  public SingleResponse<Result> undoDisbursalLoan(@PathVariable("id") Long id,
      @RequestBody @Valid UndoDisbursalLoanRequest undoDisbursalLoanRequest) {
    return loanService.undoDisbursalLoan(id, undoDisbursalLoanRequest);
  }

  @Operation(summary = "Retrieve Loans", description = "Returns the list of Loans.")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(produces = APPLICATION_JSON_VALUE)
  public PageResponse<LoanSimpleDto> retrieveLoans(LoanQry loanQry) {
    return loanService.retrieveLoans(loanQry);
  }

  @Hidden
  @Operation(summary = "Retrieve a Loan")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/{id}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<LoanDetailDto> retrieveLoan(@PathVariable("id") Long id) {
    return loanService.retrieveLoan(id);
  }

  @Operation(summary = "Retrieve a Loan Info")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/info/{id}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<LoanInfoDto> retrieveLoanInfo(@PathVariable("id") Long id) {
    return loanService.retrieveLoanInfo(id);
  }

  @Operation(summary = "Retrieve a Loan Summary")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/summary/{id}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<LoanSummaryInfoDto> retrieveLoanSummary(@PathVariable("id") Long id) {
    return loanService.retrieveLoanSummary(id);
  }

  @Operation(summary = "Retrieve a Loan Detail")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/detail/{id}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<LoanDetailInfoDto> retrieveLoanDetail(@PathVariable("id") Long id) {
    return loanService.retrieveLoanDetail(id);
  }

  @Operation(summary = "Retrieve a Loan Reschedule Payment")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/reschedule/{id}", produces = APPLICATION_JSON_VALUE)
  public SingleResponse<LoanRepaymentScheduleDto> retrieveLoanReschedulePayment(
      @PathVariable("id") Long id) {
    return loanService.retrieveLoanReschedulePayment(id);
  }

  @Operation(summary = "Retrieve a Loan Transaction")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/transaction/{id}", produces = APPLICATION_JSON_VALUE)
  public MultiResponse<LoanSimpleTransactionDto> retrieveLoanTransaction(
      @PathVariable("id") Long id) {
    return loanService.retrieveLoanTransaction(id);
  }

  @Operation(summary = "Retrieve a Loan Audit")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/audit/{id}", produces = APPLICATION_JSON_VALUE)
  public MultiResponse<AuditDto> retrieveLoanAudit(@PathVariable("id") Long id) {
    return loanService.retrieveLoanAudit(id);
  }

  @Operation(summary = "Retrieve a Loan Note")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/note/{id}", produces = APPLICATION_JSON_VALUE)
  public MultiResponse<LoanNoteDto> retrieveLoanNote(@PathVariable("id") Long id) {
    return loanService.retrieveLoanNote(id);
  }

  @Operation(summary = "Retrieve a Loan Guarantor")
  @ApiResponse(responseCode = "200", description = "OK")
  @GetMapping(value = "/guarantor/{id}", produces = APPLICATION_JSON_VALUE)
  public MultiResponse<LoanGuarantorDto> retrieveLoanGuarantor(@PathVariable("id") Long id) {
    return loanService.retrieveLoanGuarantor(id);
  }
}
