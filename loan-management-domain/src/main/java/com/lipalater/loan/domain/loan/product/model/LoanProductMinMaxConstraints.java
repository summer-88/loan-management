package com.lipalater.loan.domain.loan.product.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;


/**
 * LoanProductMinMaxConstraints encapsulates all the Min and Max details of a {@link LoanProduct}.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@DynamicInsert
@DynamicUpdate
@Embeddable
public class LoanProductMinMaxConstraints implements Serializable {

  @Serial
  private static final long serialVersionUID = -7576424133820100923L;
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

  public static LoanProductMinMaxConstraints createFrom(final BigDecimal minPrincipal,
      final BigDecimal maxPrincipal,
      final BigDecimal minNominalInterestRatePerPeriod,
      final BigDecimal maxNominalInterestRatePerPeriod,
      final Integer minNumberOfRepayments, final Integer maxNumberOfRepayments) {

    return new LoanProductMinMaxConstraints(minPrincipal, maxPrincipal,
        minNominalInterestRatePerPeriod,
        maxNominalInterestRatePerPeriod, minNumberOfRepayments, maxNumberOfRepayments);
  }

  public BigDecimal getMinNominalInterestRatePerPeriod() {
    return this.minNominalInterestRatePerPeriod == null ? null
        : this.minNominalInterestRatePerPeriod.stripTrailingZeros();
  }

  public BigDecimal getMaxNominalInterestRatePerPeriod() {
    return this.maxNominalInterestRatePerPeriod == null ? null
        : this.maxNominalInterestRatePerPeriod.stripTrailingZeros();
  }

  public void updateForFloatingInterestRates() {
    this.minNominalInterestRatePerPeriod = null;
    this.maxNominalInterestRatePerPeriod = null;
  }

}
