package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import java.util.HashMap;
import java.util.Map;
import lombok.Getter;

/**
 * Stores details of {@link LoanTransaction}'s that were reversed or newly created
 */
@Getter
public class ChangedTransactionDetail {

  private final Map<Long, LoanTransaction> newTransactionMappings = new HashMap<>();

}
