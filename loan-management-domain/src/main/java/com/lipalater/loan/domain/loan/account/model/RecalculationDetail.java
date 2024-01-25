package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import java.time.LocalDate;

public class RecalculationDetail {

  private LocalDate transactionDate;
  private boolean isProcessed;
  private LoanTransaction transaction;

  public RecalculationDetail(final LocalDate transactionDate, final LoanTransaction transaction) {
    this.transactionDate = transactionDate;
    this.transaction = transaction;
  }

  public LocalDate getTransactionDate() {
    return this.transactionDate;
  }

  public LoanTransaction getTransaction() {
    return this.transaction;
  }

  public boolean isProcessed() {
    return this.isProcessed;
  }

  public void setProcessed(boolean isProcessed) {
    this.isProcessed = isProcessed;
  }
}
