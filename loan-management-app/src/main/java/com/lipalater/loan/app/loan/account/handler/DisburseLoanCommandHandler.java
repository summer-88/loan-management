package com.lipalater.loan.app.loan.account.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.account.command.DisburseLoanCommand;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.exception.DateMismatchException;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.model.LoanDisbursementDetails;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.domain.loan.comp.LoanSummaryWrapper;
import com.lipalater.loan.domain.loan.product.model.LoanProduct;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.account.DisburseLoanRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN, action = ActionName.DISBURSE)
public class DisburseLoanCommandHandler implements
    CommandSourceHandler<DisburseLoanCommand, Result> {

  private final LoanRepository loanRepository;

  private final LoanSummaryWrapper loanSummaryWrapper;

  @Transactional
  @Override
  public SingleResponse<Result> processCommand(DisburseLoanCommand command) {
    Long loanId = command.getId();
    Loan loan = loanRepository.find(loanId)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN, loanId));
    DisburseLoanRequest disburseLoanRequest = command.getDisburseLoanRequest();
    if (loan.loanProduct().isDisallowExpectedDisbursements()) {
      // create artificial 'tranche/expected disbursal' as current disburse code expects it for multi-disbursal
      // products
      final LocalDate artificialExpectedDate = loan.getExpectedDisbursedOnLocalDate();
      LoanDisbursementDetails disbursementDetail = new LoanDisbursementDetails(
          artificialExpectedDate, null,
          loan.getDisbursedAmount(), null);
      disbursementDetail.updateLoan(loan);
      loan.getDisbursementDetails().add(disbursementDetail);
    }

    // Get disbursedAmount
    final BigDecimal disbursedAmount = loan.getDisbursedAmount();
    final LocalDate actualDisbursementDate = disburseLoanRequest.getActualDisbursementDate();
    // validate ActualDisbursement Date Against Expected Disbursement Date
    LoanProduct loanProduct = loan.loanProduct();
    if (loanProduct.syncExpectedWithDisbursementDate()) {
      syncExpectedDateWithActualDisbursementDate(loan, actualDisbursementDate);
    }
    this.checkClientOrGroupActive(loan);
    final LocalDate nextPossibleRepaymentDate = loan.getNextPossibleRepaymentDateForRescheduling();
    final LocalDate rescheduledRepaymentDate = disburseLoanRequest.getAdjustRepaymentDate();

    return SingleResponse.of(Result.builder().resourceId(loanId).build());
  }

  private void syncExpectedDateWithActualDisbursementDate(final Loan loan,
      LocalDate actualDisbursementDate) {
    if (!loan.getExpectedDisbursedOnLocalDate().equals(actualDisbursementDate)) {
      throw new DateMismatchException(actualDisbursementDate,
          loan.getExpectedDisbursedOnLocalDate());
    }
  }

  private void checkClientOrGroupActive(final Loan loan) {
    final Customer client = loan.client();
    if (client != null && (!client.isActive())) {
      throw new BizException("The Client with id `" + client.getId() + "` is not active");
    }
  }
}
