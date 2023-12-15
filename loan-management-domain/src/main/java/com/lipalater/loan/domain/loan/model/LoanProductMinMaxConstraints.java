package com.lipalater.loan.domain.loan.model;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;


/**
 * LoanProductMinMaxConstraints encapsulates all the Min and Max details of a {@link LoanProduct}.
 */
@Getter
@Setter
public class LoanProductMinMaxConstraints implements Serializable {

    @Serial
    private static final long serialVersionUID = -7576424133820100923L;

    private BigDecimal minPrincipal;

    private BigDecimal maxPrincipal;

    private BigDecimal minNominalInterestRatePerPeriod;

    private BigDecimal maxNominalInterestRatePerPeriod;

    private Integer minNumberOfRepayments;

    private Integer maxNumberOfRepayments;

    public static LoanProductMinMaxConstraints createFrom(final BigDecimal minPrincipal, final BigDecimal maxPrincipal,
            final BigDecimal minNominalInterestRatePerPeriod, final BigDecimal maxNominalInterestRatePerPeriod,
            final Integer minNumberOfRepayments, final Integer maxNumberOfRepayments) {

        return new LoanProductMinMaxConstraints(minPrincipal, maxPrincipal, minNominalInterestRatePerPeriod,
                maxNominalInterestRatePerPeriod, minNumberOfRepayments, maxNumberOfRepayments);
    }

    protected LoanProductMinMaxConstraints() {
        //
    }

    public LoanProductMinMaxConstraints(final BigDecimal defaultMinPrincipal, final BigDecimal defaultMaxPrincipal,
            final BigDecimal defaultMinNominalInterestRatePerPeriod, final BigDecimal defaultMaxNominalInterestRatePerPeriod,
            final Integer defaultMinNumberOfRepayments, final Integer defaultMaxNumberOfRepayments) {
        this.minPrincipal = defaultMinPrincipal;
        this.maxPrincipal = defaultMaxPrincipal;
        this.minNominalInterestRatePerPeriod = defaultMinNominalInterestRatePerPeriod;
        this.maxNominalInterestRatePerPeriod = defaultMaxNominalInterestRatePerPeriod;
        this.minNumberOfRepayments = defaultMinNumberOfRepayments;
        this.maxNumberOfRepayments = defaultMaxNumberOfRepayments;
    }

    public BigDecimal getMinNominalInterestRatePerPeriod() {
        return this.minNominalInterestRatePerPeriod == null ? null
                : BigDecimal.valueOf(Double.parseDouble(this.minNominalInterestRatePerPeriod.stripTrailingZeros().toString()));
    }

    public BigDecimal getMaxNominalInterestRatePerPeriod() {
        return this.maxNominalInterestRatePerPeriod == null ? null
                : BigDecimal.valueOf(Double.parseDouble(this.maxNominalInterestRatePerPeriod.stripTrailingZeros().toString()));
    }

    public void updateForFloatingInterestRates() {
        this.minNominalInterestRatePerPeriod = null;
        this.maxNominalInterestRatePerPeriod = null;
    }

}
