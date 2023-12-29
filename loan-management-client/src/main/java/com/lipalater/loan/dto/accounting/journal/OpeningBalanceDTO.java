package com.lipalater.loan.dto.accounting.journal;

import com.lipalater.loan.dto.accounting.glaccount.GLAccountDTO;
import com.lipalater.loan.dto.shared.DTO;
import java.time.LocalDate;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OpeningBalanceDTO extends DTO {

  private Long officeId;

  private String officeName;

  private LocalDate transactionDate;

  private GLAccountDTO contraAccount;

  private List<JournalEntryDTO> assetAccountOpeningBalances;

  private List<JournalEntryDTO> liabilityAccountOpeningBalances;

  private List<JournalEntryDTO> incomeAccountOpeningBalances;

  private List<JournalEntryDTO> equityAccountOpeningBalances;

  private List<JournalEntryDTO> expenseAccountOpeningBalances;
}
