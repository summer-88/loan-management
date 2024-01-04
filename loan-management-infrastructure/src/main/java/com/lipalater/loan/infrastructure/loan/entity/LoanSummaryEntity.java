package com.lipalater.loan.infrastructure.loan.entity;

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

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Embeddable
public class LoanSummaryEntity implements Serializable {

  @Serial
  private static final long serialVersionUID = 8222625136651639415L;

  @Column(name = "principal_disbursed_derived", scale = 6, precision = 19)
  private BigDecimal totalPrincipalDisbursed;

  @Column(name = "principal_repaid_derived", scale = 6, precision = 19)
  private BigDecimal totalPrincipalRepaid;

  @Column(name = "principal_writtenoff_derived", scale = 6, precision = 19)
  private BigDecimal totalPrincipalWrittenOff;

  @Column(name = "principal_outstanding_derived", scale = 6, precision = 19)
  private BigDecimal totalPrincipalOutstanding;

  @Column(name = "interest_charged_derived", scale = 6, precision = 19)
  private BigDecimal totalInterestCharged;

  @Column(name = "interest_repaid_derived", scale = 6, precision = 19)
  private BigDecimal totalInterestRepaid;

  @Column(name = "interest_waived_derived", scale = 6, precision = 19)
  private BigDecimal totalInterestWaived;

  @Column(name = "interest_writtenoff_derived", scale = 6, precision = 19)
  private BigDecimal totalInterestWrittenOff;

  @Column(name = "interest_outstanding_derived", scale = 6, precision = 19)
  private BigDecimal totalInterestOutstanding;

  @Column(name = "fee_charges_charged_derived", scale = 6, precision = 19)
  private BigDecimal totalFeeChargesCharged;

  @Column(name = "total_charges_due_at_disbursement_derived", scale = 6, precision = 19)
  private BigDecimal totalFeeChargesDueAtDisbursement;

  @Column(name = "fee_charges_repaid_derived", scale = 6, precision = 19)
  private BigDecimal totalFeeChargesRepaid;

  @Column(name = "fee_charges_waived_derived", scale = 6, precision = 19)
  private BigDecimal totalFeeChargesWaived;

  @Column(name = "fee_charges_writtenoff_derived", scale = 6, precision = 19)
  private BigDecimal totalFeeChargesWrittenOff;

  @Column(name = "fee_charges_outstanding_derived", scale = 6, precision = 19)
  private BigDecimal totalFeeChargesOutstanding;

  @Column(name = "penalty_charges_charged_derived", scale = 6, precision = 19)
  private BigDecimal totalPenaltyChargesCharged;

  @Column(name = "penalty_charges_repaid_derived", scale = 6, precision = 19)
  private BigDecimal totalPenaltyChargesRepaid;

  @Column(name = "penalty_charges_waived_derived", scale = 6, precision = 19)
  private BigDecimal totalPenaltyChargesWaived;

  @Column(name = "penalty_charges_writtenoff_derived", scale = 6, precision = 19)
  private BigDecimal totalPenaltyChargesWrittenOff;

  @Column(name = "penalty_charges_outstanding_derived", scale = 6, precision = 19)
  private BigDecimal totalPenaltyChargesOutstanding;

  @Column(name = "total_expected_repayment_derived", scale = 6, precision = 19)
  private BigDecimal totalExpectedRepayment;

  @Column(name = "total_repayment_derived", scale = 6, precision = 19)
  private BigDecimal totalRepayment;

  @Column(name = "total_expected_costofloan_derived", scale = 6, precision = 19)
  private BigDecimal totalExpectedCostOfLoan;

  @Column(name = "total_costofloan_derived", scale = 6, precision = 19)
  private BigDecimal totalCostOfLoan;

  @Column(name = "total_waived_derived", scale = 6, precision = 19)
  private BigDecimal totalWaived;

  @Column(name = "total_writtenoff_derived", scale = 6, precision = 19)
  private BigDecimal totalWrittenOff;

  @Column(name = "total_outstanding_derived", scale = 6, precision = 19)
  private BigDecimal totalOutstanding;
}
