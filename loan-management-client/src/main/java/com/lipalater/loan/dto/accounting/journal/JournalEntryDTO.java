package com.lipalater.loan.dto.accounting.journal;

import com.lipalater.loan.dto.accounting.enums.AccountType;
import com.lipalater.loan.dto.accounting.enums.JournalType;
import com.lipalater.loan.dto.shared.DTO;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JournalEntryDTO extends DTO {

  private Long officeId;

  private String officeName;

  private String glAccountName;

  private Long glAccountId;

  private String glAccountCode;

  private AccountType glAccountType;

  private LocalDate transactionDate;

  private JournalType journalEntryType;

  private BigDecimal amount;

  private String currency;

  private String transactionId;

  private Boolean manualEntry;

  private String entityType;

  private Long entityId;

  private String comments;

  private Boolean reversed;

  private String referenceNumber;

  private Long paymentTypeId;

  private String currencyCode;

  private String accountNumber;

  private String checkNumber;

  private String routingCode;

  private String receiptNumber;

  private String bankNumber;
}
