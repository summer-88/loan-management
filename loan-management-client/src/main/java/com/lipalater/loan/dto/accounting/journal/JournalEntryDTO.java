package com.lipalater.loan.dto.accounting.journal;

import com.lipalater.loan.dto.accounting.enums.GLAccountType;
import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import com.lipalater.loan.dto.accounting.enums.PortfolioProductType;
import com.lipalater.loan.dto.product.loan.enums.LoanTransactionType;
import com.lipalater.loan.dto.shared.DTO;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JournalEntryDTO extends DTO {

  private Long id;

  private Long officeId;

  private String officeName;

  private String glAccountName;

  private Long glAccountId;

  private String glAccountCode;

  private GLAccountType glAccountType;

  private LocalDate transactionDate;

  private JournalEntryType journalEntryType;

  private BigDecimal amount;

  private String transactionId;

  private LoanTransactionType loanTransactionType;

  private Boolean manualEntry;

  private Boolean reversed;

  private PortfolioProductType entityType;

  private Long entityId;

  private String reference;
}
