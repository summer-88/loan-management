package com.lipalater.loan.infrastructure.loan.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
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
public class MoneyEntity {

  @Column(name = "currency_code", length = 3)
  private String currencyCode;

  @Column(name = "currency_digits")
  private Integer currencyDigitsAfterDecimal;

  @Column(name = "currency_multiples_of")
  private Integer inMultiplesOf;

  @Column(name = "amount", scale = 6, precision = 19)
  private BigDecimal amount;
}
