package com.lipalater.loan.dto.loan.account;

import com.lipalater.loan.dto.system.audit.AuditDto;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "LoanDetailDto")
public class LoanDetailDto implements Serializable {

  @Serial
  private static final long serialVersionUID = -300984847329277005L;

  private LoanInfoDto info;

  private LoanSummaryInfoDto summary;

  private LoanDetailInfoDto detail;

  private LoanRepaymentScheduleDto repaymentSchedule;

  private List<LoanSimpleTransactionDto> transactions;

  private List<AuditDto> audits;
}
