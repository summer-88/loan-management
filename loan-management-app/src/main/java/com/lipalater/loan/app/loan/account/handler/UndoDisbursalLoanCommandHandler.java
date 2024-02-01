package com.lipalater.loan.app.loan.account.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.account.command.UndoDisbursalLoanCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.data.ScheduleGeneratorDTO;
import com.lipalater.loan.domain.loan.account.model.DefaultLoanLifecycleStateMachine;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.domain.loan.account.service.LoanUtilService;
import com.lipalater.loan.domain.loan.comp.LoanRepaymentScheduleTransactionProcessorFactory;
import com.lipalater.loan.domain.loan.comp.LoanSummaryWrapper;
import com.lipalater.loan.domain.loan.model.MonetaryCurrency;
import com.lipalater.loan.domain.note.entity.Note;
import com.lipalater.loan.domain.note.repository.NoteRepository;
import com.lipalater.loan.domain.organisation.model.Currency;
import com.lipalater.loan.domain.organisation.repository.CurrencyRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN, action = ActionName.UNDO_DISBURSAL)
public class UndoDisbursalLoanCommandHandler implements
    CommandSourceHandler<UndoDisbursalLoanCommand, Result> {

  private final LoanRepository loanRepository;

  private final CurrencyRepository currencyRepository;

  private final LoanUtilService loanUtilService;

  private final LoanSummaryWrapper loanSummaryWrapper;

  private final NoteRepository noteRepository;

  private final LoanRepaymentScheduleTransactionProcessorFactory loanRepaymentScheduleTransactionProcessorFactory;

  @Transactional
  @Override
  public SingleResponse<Result> processCommand(UndoDisbursalLoanCommand command) {
    Long loanId = command.getId();
    Loan loan = loanRepository.find(loanId)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN, loanId));
    loan.setHelpers(new DefaultLoanLifecycleStateMachine(), loanSummaryWrapper,
        loanRepaymentScheduleTransactionProcessorFactory);
    final List<Long> existingTransactionIds = new ArrayList<>();
    final List<Long> existingReversedTransactionIds = new ArrayList<>();
    //
    final MonetaryCurrency currency = loan.getCurrency();
    final Currency applicationCurrency = this.currencyRepository.findByCode(currency.getCode())
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.CURRENCY, currency.getCode()));

    final LocalDate recalculateFrom = null;
    loan.setActualDisbursementDate(null);
    ScheduleGeneratorDTO scheduleGeneratorDTO = this.loanUtilService.buildScheduleGeneratorDTO(loan,
        recalculateFrom);

    // Remove post dated checks if added.
    loan.removePostDatedChecks();

    final Map<String, Object> changes = loan.undoDisbursal(scheduleGeneratorDTO,
        existingTransactionIds,
        existingReversedTransactionIds);

    if (!changes.isEmpty()) {
      loanRepository.save(loan);
      String noteText = command.getUndoDisbursalLoanRequest().getNote();
      if (StringUtils.isNotBlank(noteText)) {
        final Note note = Note.loanNote(loan, noteText);
        this.noteRepository.save(note);
      }

      boolean isAccountTransfer = false;
      final Map<String, Object> accountingBridgeData = loan.deriveAccountingBridgeData(
          applicationCurrency.toData(),
          existingTransactionIds, existingReversedTransactionIds, isAccountTransfer);
    }
    return SingleResponse.of(Result.builder().resourceId(loanId).build());
  }
}
