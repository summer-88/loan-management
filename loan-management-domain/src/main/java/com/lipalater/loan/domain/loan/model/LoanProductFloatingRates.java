package com.lipalater.loan.domain.loan.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.dto.loan.product.FloatingRateDTO;
import com.lipalater.loan.dto.loan.product.FloatingRatePeriodData;
import java.io.Serial;
import java.math.BigDecimal;
import java.util.Collection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class LoanProductFloatingRates extends BaseModel {

    @Serial
    private static final long serialVersionUID = -8759104557472520695L;

    private LoanProduct loanProduct;

    private FloatingRate floatingRate;

    private BigDecimal interestRateDifferential;

    private BigDecimal minDifferentialLendingRate;

    private BigDecimal defaultDifferentialLendingRate;

    private BigDecimal maxDifferentialLendingRate;

    private boolean isFloatingInterestRateCalculationAllowed;

    public LoanProductFloatingRates() {

    }

    public LoanProductFloatingRates(FloatingRate floatingRate, LoanProduct loanProduct, BigDecimal interestRateDifferential,
            BigDecimal minDifferentialLendingRate, BigDecimal maxDifferentialLendingRate, BigDecimal defaultDifferentialLendingRate,
            boolean isFloatingInterestRateCalculationAllowed) {
        this.floatingRate = floatingRate;
        this.loanProduct = loanProduct;
        this.interestRateDifferential = interestRateDifferential;
        this.minDifferentialLendingRate = minDifferentialLendingRate;
        this.maxDifferentialLendingRate = maxDifferentialLendingRate;
        this.defaultDifferentialLendingRate = defaultDifferentialLendingRate;
        this.isFloatingInterestRateCalculationAllowed = isFloatingInterestRateCalculationAllowed;
    }

    public boolean isFloatingInterestRateCalculationAllowed() {
        return this.isFloatingInterestRateCalculationAllowed;
    }

    public Collection<FloatingRatePeriodData> fetchInterestRates(final FloatingRateDTO floatingRateDTO) {
        floatingRateDTO.addInterestRateDiff(this.interestRateDifferential);
        return floatingRate.fetchInterestRates(floatingRateDTO);

    }

}
