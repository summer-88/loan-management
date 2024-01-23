package com.lipalater.loan.domain.loan.account.model;

import com.lipalater.loan.dto.product.loan.enums.InterestType;
import org.springframework.stereotype.Component;

@Component
public class DefaultLoanScheduleGeneratorFactory implements LoanScheduleGeneratorFactory {

  @Override
  public LoanScheduleGenerator create(final InterestType interestType) {

    LoanScheduleGenerator loanScheduleGenerator = null;

    switch (interestType) {
      case FLAT:
        loanScheduleGenerator = new FlatInterestLoanScheduleGenerator();
        break;
      case DECLINING_BALANCE:
        loanScheduleGenerator = new DecliningBalanceInterestLoanScheduleGenerator();
        break;
      case INVALID:
        break;
    }

    return loanScheduleGenerator;
  }

}
