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

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@DynamicInsert
@DynamicUpdate
@Embeddable
public class LoanProductTrancheDetails implements Serializable {

  @Serial
  private static final long serialVersionUID = -3215876345595207357L;
  @Column(name = "allow_multiple_disbursals")
  private boolean multiDisburseLoan;
  @Column(name = "max_disbursals")
  private Integer maxTrancheCount;
  @Column(name = "max_outstanding_loan_balance", scale = 6, precision = 19)
  private BigDecimal outstandingLoanBalance;

}
