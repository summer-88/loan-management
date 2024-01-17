package com.lipalater.loan.domain.saving.interest;

import java.math.BigDecimal;
import lombok.Getter;

@Getter
public class CompoundInterestValues {

    private BigDecimal compoundedInterest;
    private BigDecimal uncompoundedInterest;

    public CompoundInterestValues(final BigDecimal compoundedInterest, final BigDecimal uncompoundedInterest) {
        this.compoundedInterest = compoundedInterest;
        this.uncompoundedInterest = uncompoundedInterest;
    }

    public void setcompoundedInterest(BigDecimal interestToBeCompounded) {
        this.compoundedInterest = interestToBeCompounded;
    }

    public void setuncompoundedInterest(BigDecimal interestToBeUncompounded) {
        this.uncompoundedInterest = interestToBeUncompounded;
    }

    public void setZeroForInterestToBeUncompounded() {
        this.uncompoundedInterest = BigDecimal.ZERO;
    }

}
