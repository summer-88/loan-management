package com.lipalater.loan.infrastracture.loan.entity;

import com.lipalater.loan.domain.loan.model.LoanProduct;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

/**
 * LoanProductMinMaxConstraintsEntity encapsulates all the Min and Max details of a {@link LoanProduct}.
 */
@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Embeddable
public class LoanProductMinMaxConstraintsEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = -1320833161053527648L;

    @Column(name = "min_principal_amount", scale = 6, precision = 19)
    private BigDecimal minPrincipal;

    @Column(name = "max_principal_amount", scale = 6, precision = 19)
    private BigDecimal maxPrincipal;

    @Column(name = "min_nominal_interest_rate_per_period", scale = 6, precision = 19)
    private BigDecimal minNominalInterestRatePerPeriod;

    @Column(name = "max_nominal_interest_rate_per_period", scale = 6, precision = 19)
    private BigDecimal maxNominalInterestRatePerPeriod;

    @Column(name = "min_number_of_repayments")
    private Integer minNumberOfRepayments;

    @Column(name = "max_number_of_repayments")
    private Integer maxNumberOfRepayments;
}
