package com.lipalater.loan.domain.saving.account.comparator;

import com.lipalater.loan.domain.saving.account.entity.SavingsAccountTransaction;
import java.util.Comparator;

/**
 * Sort savings account transactions by transaction date and transaction type placing
 */
public class SavingsAccountTransactionComparator implements Comparator<SavingsAccountTransaction> {

    @Override
    public int compare(final SavingsAccountTransaction o1, final SavingsAccountTransaction o2) {
        int compareResult = 0;
        final int comparison = o1.transactionLocalDate().compareTo(o2.transactionLocalDate());
        if (comparison == 0) {
            compareResult = o1.getCreatedDate().compareTo(o2.getCreatedDate());
            if (compareResult == 0 && o1.getId() != null && o2.getId() != null) {
                compareResult = o1.getId().compareTo(o2.getId());
            } else {
                compareResult = comparison;
            }
        } else {
            compareResult = comparison;
        }
        return compareResult;
    }
}
