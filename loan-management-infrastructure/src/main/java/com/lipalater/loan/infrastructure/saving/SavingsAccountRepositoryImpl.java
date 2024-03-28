package com.lipalater.loan.infrastructure.saving;

import com.lipalater.loan.domain.saving.account.entity.SavingsAccount;
import com.lipalater.loan.domain.saving.account.repository.SavingsAccountRepository;
import com.lipalater.loan.infrastructure.saving.repository.SavingsAccountJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

/**
 * @author Tony 2024/2/19
 */
@Repository
@RequiredArgsConstructor
public class SavingsAccountRepositoryImpl implements SavingsAccountRepository {

  private final SavingsAccountJpaRepository savingsAccountJpaRepository;

  @Override
  public SavingsAccount save(SavingsAccount savingsAccount) {
    return savingsAccountJpaRepository.saveAndFlush(savingsAccount);
  }

  @Override
  public Optional<SavingsAccount> find(Long id) {
    return savingsAccountJpaRepository.findById(id);
  }

  @Override
  public Long delete(Long id) {
    savingsAccountJpaRepository.deleteById(id);
    return id;
  }

  @Override
  public SavingsAccount findSavingsWithNotFoundDetection(Long savingsId,
      boolean backdatedTxnsAllowedTill) {
    SavingsAccount account = savingsAccountJpaRepository.findById(savingsId).orElseThrow();
    if (!backdatedTxnsAllowedTill) {
      account.loadLazyCollections();
    }
    return account;
  }
}
