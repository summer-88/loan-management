package com.lipalater.loan.app.loan.account.handler;

import com.lipalater.loan.app.authentication.CustomUser;
import com.lipalater.loan.app.authentication.SecurityUtils;
import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.account.command.ApproveLoanCommand;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.exception.BizException;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.data.ScheduleGeneratorDTO;
import com.lipalater.loan.domain.loan.account.model.DefaultLoanLifecycleStateMachine;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.model.LoanLifecycleStateMachine;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.domain.loan.account.service.LoanUtilService;
import com.lipalater.loan.domain.loan.model.Money;
import com.lipalater.loan.domain.loan.service.FindDomainService;
import com.lipalater.loan.domain.note.entity.Note;
import com.lipalater.loan.domain.note.repository.NoteRepository;
import com.lipalater.loan.domain.organisation.model.User;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.account.ApproveLoanRequest;
import com.lipalater.loan.dto.loan.enums.LoanStatus;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.LOAN, action = ActionName.APPROVE)
public class ApproveLoanCommandHandler implements CommandSourceHandler<ApproveLoanCommand, Result> {

  private final LoanRepository loanRepository;

  private final FindDomainService findDomainService;

  private final LoanUtilService loanUtilService;

  private final NoteRepository noteRepository;

  @Transactional
  @Override
  public SingleResponse<Result> processCommand(ApproveLoanCommand command) {
    CustomUser customUser = SecurityUtils.getCurrentUser();
    User currentUser = null;
    if (customUser != null) {
      currentUser = findDomainService.findUserByIdIfProvided(customUser.getId());
    }
    Long loanId = command.getId();
    Loan loan = loanRepository.find(loanId)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN, loanId));
    ApproveLoanRequest approveLoanRequest = command.getApproveLoanRequest();
    this.checkClientOrGroupActive(loan);
    Money principal = loan.getPrincipal();
    BigDecimal approvedLoanAmount = approveLoanRequest.getApprovedLoanAmount();
    loan.loanApplicationApproval(currentUser, approveLoanRequest.getApprovedOnDate(),
        approvedLoanAmount, defaultLoanLifecycleStateMachine());
    if (approvedLoanAmount != null && approvedLoanAmount.compareTo(principal.getAmount()) != 0) {
      ScheduleGeneratorDTO scheduleGeneratorDTO = loanUtilService.buildScheduleGeneratorDTO(loan,
          null);
      loan.regenerateRepaymentSchedule(scheduleGeneratorDTO);
    }
    this.loanRepository.save(loan);
    final String noteText = approveLoanRequest.getNotes();
    if (StringUtils.isNotBlank(noteText)) {
      final Note note = Note.loanNote(loan, noteText);
      this.noteRepository.save(note);
    }
    return SingleResponse.of(Result.builder().resourceId(loanId).build());
  }

  private void checkClientOrGroupActive(final Loan loan) {
    final Customer client = loan.client();
    if (client != null && (!client.isActive())) {
      throw new BizException("The Client with id `" + client.getId() + "` is not active");
    }
  }

  private LoanLifecycleStateMachine defaultLoanLifecycleStateMachine() {
    final List<LoanStatus> allowedLoanStatuses = Arrays.asList(LoanStatus.values());
    return new DefaultLoanLifecycleStateMachine(allowedLoanStatuses);
  }
}
