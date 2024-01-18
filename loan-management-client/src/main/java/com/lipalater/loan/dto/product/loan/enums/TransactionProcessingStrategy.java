package com.lipalater.loan.dto.product.loan.enums;

public enum TransactionProcessingStrategy {
  PENALTIES_FEES_INTEREST_PRINCIPAL,
  PRINCIPAL_INTEREST_PENALTIES_FEES,
  INTEREST_PRINCIPAL_PENALTIES_FEES;

  public boolean isStandardStrategy() {
    return this.equals(PENALTIES_FEES_INTEREST_PRINCIPAL);
  }

  public boolean isHeavensFamilyStrategy() {
    return this.equals(PENALTIES_FEES_INTEREST_PRINCIPAL);
  }

  public boolean isEarlyPaymentStrategy() {
    return this.equals(PENALTIES_FEES_INTEREST_PRINCIPAL);
  }

  public boolean isCreocoreStrategy() {
    return this.equals(PENALTIES_FEES_INTEREST_PRINCIPAL);
  }

  public boolean isIndianRBIStrategy() {
    return this.equals(PENALTIES_FEES_INTEREST_PRINCIPAL);
  }

  public boolean isPrincipalInterestPenaltiesFeesOrderStrategy() {
    return this.equals(PRINCIPAL_INTEREST_PENALTIES_FEES);
  }

  public boolean isInterestPrincipalPenaltiesFeesOrderStrategy() {
    return this.equals(INTEREST_PRINCIPAL_PENALTIES_FEES);
  }
}
