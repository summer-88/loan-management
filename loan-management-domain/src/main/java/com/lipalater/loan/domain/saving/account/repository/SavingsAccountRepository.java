package com.lipalater.loan.domain.saving.account.repository;

import com.lipalater.loan.domain.saving.account.entity.SavingsAccount;
import com.lipalater.loan.domain.shared.BaseRepository;

/**
 * @author Tony 2024/2/19
 */
public interface SavingsAccountRepository extends BaseRepository<SavingsAccount,Long> {

  SavingsAccount findSavingsWithNotFoundDetection(final Long savingsId, final boolean backdatedTxnsAllowedTill);

}
