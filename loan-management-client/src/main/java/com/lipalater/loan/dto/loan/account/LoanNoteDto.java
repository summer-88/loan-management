package com.lipalater.loan.dto.loan.account;

import com.lipalater.loan.dto.loan.enums.NoteType;
import com.lipalater.loan.dto.shared.DTO;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "LoanNoteDto")
public class LoanNoteDto extends DTO {

  @Serial
  private static final long serialVersionUID = -3176213225023440369L;

  private Long id;
  private Long clientId;
  private Long groupId;
  private Long loanId;
  private Long loanTransactionId;
  private Long savingAccountId;
  private NoteType noteType;
  private String note;
}
