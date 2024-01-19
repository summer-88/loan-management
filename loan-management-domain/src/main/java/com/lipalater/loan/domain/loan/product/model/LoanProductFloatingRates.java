package com.lipalater.loan.domain.loan.product.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.loan.model.FloatingRate;
import com.lipalater.loan.dto.product.loan.FloatingRateDTO;
import com.lipalater.loan.dto.product.loan.data.FloatingRatePeriodData;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import java.math.BigDecimal;
import java.util.Collection;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;


@Getter
@Setter
@ToString(callSuper = true)
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_product_loan_floating_rates")
public class LoanProductFloatingRates extends BaseEntity<LoanProductFloatingRates> {

  @Serial
  private static final long serialVersionUID = -8759104557472520695L;
  @OneToOne
  @JoinColumn(name = "loan_product_id", nullable = false)
  private LoanProduct loanProduct;
  @ManyToOne
  @JoinColumn(name = "floating_rates_id", nullable = false)
  private FloatingRate floatingRate;
  @Column(name = "interest_rate_differential", nullable = false)
  private BigDecimal interestRateDifferential;
  @Column(name = "min_differential_lending_rate", nullable = false)
  private BigDecimal minDifferentialLendingRate;
  @Column(name = "default_differential_lending_rate", nullable = false)
  private BigDecimal defaultDifferentialLendingRate;
  @Column(name = "max_differential_lending_rate", nullable = false)
  private BigDecimal maxDifferentialLendingRate;
  @Column(name = "is_floating_interest_rate_calculation_allowed", nullable = false)
  private boolean isFloatingInterestRateCalculationAllowed;

  public LoanProductFloatingRates() {

  }

  public LoanProductFloatingRates(FloatingRate floatingRate, LoanProduct loanProduct,
      BigDecimal interestRateDifferential,
      BigDecimal minDifferentialLendingRate, BigDecimal maxDifferentialLendingRate,
      BigDecimal defaultDifferentialLendingRate,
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

  public Collection<FloatingRatePeriodData> fetchInterestRates(
      final FloatingRateDTO floatingRateDTO) {
    floatingRateDTO.addInterestRateDiff(this.interestRateDifferential);
    return floatingRate.fetchInterestRates(floatingRateDTO);

  }

}
