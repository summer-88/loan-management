package com.lipalater.loan.app.loan.guarantor.handler;

import com.lipalater.loan.app.command.annotation.CommandType;
import com.lipalater.loan.app.command.handler.CommandSourceHandler;
import com.lipalater.loan.app.loan.guarantor.command.CreateGuarantorCommand;
import com.lipalater.loan.domain.exception.ExceptionFactory;
import com.lipalater.loan.domain.loan.account.model.Loan;
import com.lipalater.loan.domain.loan.account.repository.LoanRepository;
import com.lipalater.loan.domain.loan.guarantor.entity.Guarantor;
import com.lipalater.loan.domain.loan.guarantor.repository.GuarantorRepository;
import com.lipalater.loan.domain.system.model.CodeValue;
import com.lipalater.loan.domain.system.repository.CodeValueRepository;
import com.lipalater.loan.dto.data.ActionName;
import com.lipalater.loan.dto.data.EntityName;
import com.lipalater.loan.dto.data.Result;
import com.lipalater.loan.dto.loan.guarantor.PostGuarantorRequest;
import com.lipalater.loan.dto.loan.guarantor.enums.GuarantorType;
import com.lipalater.loan.dto.shared.SingleResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@CommandType(entity = EntityName.GUARANTOR, action = ActionName.CREATE)
public class CreateGuarantorCommandHandler implements
    CommandSourceHandler<CreateGuarantorCommand, Result> {

  private final LoanRepository loanRepository;
  private final CodeValueRepository codeValueRepository;
  private final GuarantorRepository guarantorRepository;

  @Override
  public SingleResponse<Result> processCommand(CreateGuarantorCommand command) {
    Long loanId = command.getLoanId();
    Loan loan = loanRepository.find(loanId)
        .orElseThrow(() -> ExceptionFactory.notFound(EntityName.LOAN, loanId));
    if (!loan.status().isActiveOrAwaitingApprovalOrDisbursal()) {
      throw ExceptionFactory
          .bizException(
              "Loan with id" + loanId + " is not active or awaiting approval or disbursal");
    }
    PostGuarantorRequest postGuarantorRequest = command.getPostGuarantorRequest();
    Long clientRelationshipTypeId = postGuarantorRequest.getClientRelationshipTypeId();
    CodeValue codeValue = codeValueRepository.find(clientRelationshipTypeId).orElse(null);
    Long entityId = postGuarantorRequest.getEntityId();
    GuarantorType guarantorType = postGuarantorRequest.getGuarantorType();
    List<Guarantor> existGuarantorList = guarantorRepository.findByLoan(loan);
    for (final Guarantor availableGuarantor : existGuarantorList) {
      if (availableGuarantor.getEntityId() != null && availableGuarantor.getEntityId()
          .equals(entityId)
          && availableGuarantor.getGuarantorType().equals(guarantorType)
          && availableGuarantor.isActive()) {

      }
    }

    return null;
  }
}
