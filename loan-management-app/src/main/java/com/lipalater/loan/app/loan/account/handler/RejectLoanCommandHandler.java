package com.lipalater.loan.app.loan.account.handler;

import com.lipalater.loan.app.authentication.CustomUser;
import com.lipalater.loan.app.authentication.SecurityUtils;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.account.command.RejectLoanCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.model.DefaultLoanLifecycleStateMachine;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.domain.loan.service.FindDomainService;
import com.lipalater.loan.domain.note.entity.Note;
import com.lipalater.loan.domain.note.repository.NoteRepository;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.account.RejectLoanRequest;
import com.lipalater.loan.dto.shared.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN, action = ActionName.REJECT)
public class RejectLoanCommandHandler implements CommandSourceHandler<RejectLoanCommand, Result> {

  private final LoanRepository loanRepository;

  private final FindDomainService findDomainService;

  private final NoteRepository noteRepository;

  @Transactional
  @Override
  public SingleResponse<Result> processCommand(RejectLoanCommand command) {
    CustomUser customUser = SecurityUtils.getCurrentUser();
    User currentUser = null;
    if (customUser != null) {
      currentUser = findDomainService.findUserByIdIfProvided(customUser.getId());
    }
    Long loanId = command.getId();
    Loan loan = loanRepository.find(loanId)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN, loanId));
    RejectLoanRequest rejectLoanRequest = command.getRejectLoanRequest();
    loan.loanApplicationRejection(currentUser, rejectLoanRequest.getRejectedOnDate(),
        new DefaultLoanLifecycleStateMachine());
    this.loanRepository.save(loan);
    final String noteText = rejectLoanRequest.getNote();
    if (StringUtils.isNotBlank(noteText)) {
      final Note note = Note.loanNote(loan, noteText);
      this.noteRepository.save(note);
    }
    return SingleResponse.of(Result.builder().resourceId(loanId).build());
  }
}
