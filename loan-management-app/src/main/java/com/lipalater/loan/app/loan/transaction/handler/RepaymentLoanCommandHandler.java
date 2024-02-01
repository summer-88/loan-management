package com.lipalater.loan.app.loan.transaction.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.transaction.command.RepaymentLoanCommand;
import com.lipalater.loan.domain.accounting.model.PaymentDetail;
import com.lipalater.loan.domain.accounting.service.PaymentDetailWriteService;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.data.HolidayDetailDTO;
import com.lipalater.loan.domain.loan.account.model.DefaultLoanLifecycleStateMachine;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.domain.loan.account.service.LoanAccountDomainService;
import com.lipalater.loan.domain.loan.comp.LoanRepaymentScheduleTransactionProcessorFactory;
import com.lipalater.loan.domain.loan.comp.LoanSummaryWrapper;
import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.loan.transaction.PostLoansLoanIdTransactionsRequest;
import com.lipalater.loan.dto.loan.transaction.PostLoansLoanIdTransactionsResponse;
import com.lipalater.loan.dto.product.loan.enums.LoanTransactionType;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN, action = ActionName.REPAYMENT)
public class RepaymentLoanCommandHandler implements
    CommandSourceHandler<RepaymentLoanCommand, PostLoansLoanIdTransactionsResponse> {

  private final LoanRepository loanRepository;
  private final PaymentDetailWriteService paymentDetailWriteService;
  private final LoanAccountDomainService loanAccountDomainService;
  private final LoanSummaryWrapper loanSummaryWrapper;
  private final LoanRepaymentScheduleTransactionProcessorFactory loanRepaymentScheduleTransactionProcessorFactory;

  @Transactional
  @Override
  public SingleResponse<PostLoansLoanIdTransactionsResponse> processCommand(
      RepaymentLoanCommand command) {
    PostLoansLoanIdTransactionsRequest repaymentLoanRequest = command.getRepaymentLoanRequest();
    Long loanId = command.getId();
    Loan loan = loanRepository.find(loanId)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN, loanId));
    loan.setHelpers(new DefaultLoanLifecycleStateMachine(), this.loanSummaryWrapper,
        this.loanRepaymentScheduleTransactionProcessorFactory);
    PaymentDetail paymentDetail = paymentDetailWriteService.createPaymentDetail(
        repaymentLoanRequest.getPaymentTypeId(), repaymentLoanRequest.getAccountNumber(),
        repaymentLoanRequest.getCheckNumber(), repaymentLoanRequest.getRoutingCode(),
        repaymentLoanRequest.getReceiptNumber(), repaymentLoanRequest.getBankNumber());
    LocalDate transactionDate = repaymentLoanRequest.getTransactionDate();
    BigDecimal transactionAmount = repaymentLoanRequest.getTransactionAmount();
    String noteText = repaymentLoanRequest.getNote();
    String txnExternalId = repaymentLoanRequest.getExternalId();
    final Boolean isHolidayValidationDone = false;
    final HolidayDetailDTO holidayDetailDto = null;
    boolean isAccountTransfer = false;
    LoanTransaction loanTransaction = this.loanAccountDomainService.makeRepayment(
        LoanTransactionType.REPAYMENT, loan,
        transactionDate, transactionAmount, paymentDetail, noteText, txnExternalId,
        false, isAccountTransfer, holidayDetailDto, isHolidayValidationDone, false);

    return SingleResponse.of(new PostLoansLoanIdTransactionsResponse(loan.getOfficeId(),
        loan.getClientId(), loan.getId(), loanTransaction.getId()));
  }
}
