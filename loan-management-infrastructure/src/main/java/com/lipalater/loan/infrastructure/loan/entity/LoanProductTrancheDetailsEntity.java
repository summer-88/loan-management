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
public class LoanProductTrancheDetailsEntity implements Serializable {

  @Serial
  private static final long serialVersionUID = -4893315641020934362L;

  @Column(name = "allow_multiple_disbursals")
  private boolean multiDisburseLoan;

  @Column(name = "max_disbursals")
  private Integer maxTrancheCount;

  @Column(name = "max_outstanding_loan_balance", scale = 6, precision = 19)
  private BigDecimal outstandingLoanBalance;

}
