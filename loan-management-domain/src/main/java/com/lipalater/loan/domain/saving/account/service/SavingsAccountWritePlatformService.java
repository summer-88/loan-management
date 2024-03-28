package com.lipalater.loan.domain.saving.account.service;

/**
 * @author Tony 2024/2/19
 */
public interface SavingsAccountWritePlatformService {
  void undoTransaction(Long savingsId, Long transactionId, boolean allowAccountTransferModification);
}
