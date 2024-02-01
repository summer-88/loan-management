package com.lipalater.loan.app.loan.account.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.account.command.UndoApprovalLoanCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.data.ScheduleGeneratorDTO;
import com.lipalater.loan.domain.loan.account.model.DefaultLoanLifecycleStateMachine;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.domain.loan.account.service.LoanUtilService;
import com.lipalater.loan.domain.note.entity.Note;
import com.lipalater.loan.domain.note.repository.NoteRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN, action = ActionName.UNDO_APPROVAL)
public class UndoApprovalLoanCommandHandler implements
    CommandSourceHandler<UndoApprovalLoanCommand, Result> {

  private final LoanRepository loanRepository;

  private final LoanUtilService loanUtilService;

  private final NoteRepository noteRepository;

  @Transactional
  @Override
  public SingleResponse<Result> processCommand(UndoApprovalLoanCommand command) {
    Long loanId = command.getId();
    Loan loan = loanRepository.find(loanId)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN, loanId));
    Map<String, Object> changes = loan.undoApproval(new DefaultLoanLifecycleStateMachine());
    if (!changes.isEmpty()) {

      // If loan approved amount is not same as loan amount demanded, then
      // during undo, restore the demand amount to principal amount.

      if (changes.containsKey("approvedLoanAmount")
          || changes.containsKey("principal")) {
        ScheduleGeneratorDTO scheduleGeneratorDTO = this.loanUtilService.buildScheduleGeneratorDTO(
            loan,
            null);
        loan.regenerateRepaymentSchedule(scheduleGeneratorDTO);
      }

      loan.adjustNetDisbursalAmount(loan.getProposedPrincipal());

      loanRepository.save(loan);

      final String noteText = command.getUndoApprovalLoanRequest().getNote();
      if (StringUtils.isNotBlank(noteText)) {
        final Note note = Note.loanNote(loan, noteText);
        this.noteRepository.save(note);
      }
    }
    return SingleResponse.of(Result.builder().resourceId(loanId).build());
  }
}
