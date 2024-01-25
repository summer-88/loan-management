package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.domain.loan.transaction.entity.LoanTransaction;
import java.util.Comparator;

/**
 * Sort loan transactions by transaction date, created date and transaction type placing
 */
public class LoanTransactionComparator implements Comparator<LoanTransaction> {

  @Override
  public int compare(final LoanTransaction o1, final LoanTransaction o2) {
    int compareResult = 0;
    final int comparison = o1.getTransactionDate().compareTo(o2.getTransactionDate());
    /**
     * For transactions bearing the same transaction date, we sort transactions based on created date (when
     * available) after which sorting for waivers takes place
     **/
    if (comparison == 0) {
      int comparisonBasedOnCreatedDate = 0;
      if (o1.isIncomePosting() && o2.isNotIncomePosting()) {
        compareResult = -1;
      } else if (o1.isNotIncomePosting() && o2.isIncomePosting()) {
        compareResult = 1;
      } else {
        compareResult = 0;
      }
      if (o1.getCreatedAt() != null && o2.getCreatedAt() != null) {
        comparisonBasedOnCreatedDate = o1.getCreatedAt().compareTo(o2.getCreatedAt());
      }
      // equal transaction dates
      if (comparisonBasedOnCreatedDate == 0) {
        if (o1.isWaiver() && o2.isNotWaiver()) {
          compareResult = -1;
        } else if (o1.isNotWaiver() && o2.isWaiver()) {
          compareResult = 1;
        } else {
          compareResult = 0;
        }
      }
    } else {
      compareResult = comparison;
    }

    return compareResult;
  }

}
