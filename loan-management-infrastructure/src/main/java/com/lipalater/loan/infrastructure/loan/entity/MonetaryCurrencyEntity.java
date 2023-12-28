package com.lipalater.loan.infrastructure.loan.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serial;
import java.io.Serializable;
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
public class MonetaryCurrencyEntity implements Serializable {

  @Serial
  private static final long serialVersionUID = 3509832528124681480L;

  @Column(name = "currency_code", length = 8, nullable = false)
  private String code;

  @Column(name = "currency_digits", nullable = false)
  private int digitsAfterDecimal;

  @Column(name = "currency_multiples_of")
  private Integer inMultiplesOf;

}
