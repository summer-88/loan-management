package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.organisation.model.Office;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.accounting.enums.JournalEntryType;
import com.lipalater.loan.dto.accounting.enums.PortfolioProductType;
import java.io.Serial;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class JournalEntry extends AuditableModel implements Entity<JournalEntry, Long> {

  @Serial
  private static final long serialVersionUID = -1448090408448942922L;

  private Office office;

  private PaymentDetail paymentDetail;

  private GLAccount glAccount;

  private LocalDate transactionDate;

  private JournalEntryType journalEntryType;

  private BigDecimal amount;

  private String currency;

  private String transactionId;

  private Boolean manualEntry = false;

  private PortfolioProductType entityType;

  private Long entityId;

  private String comments;

  private Boolean reversed = false;

  private JournalEntry reversalJournalEntry;

  private String referenceNumber;

  private Long paymentTypeId;

  private String currencyCode;

  private String accountNumber;

  private String checkNumber;

  private String routingCode;

  private String receiptNumber;

  private String bankNumber;

  @Override
  public Long id() {
    return getId();
  }
}
