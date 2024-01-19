package com.lipalater.loan.dto.loan.paymenttype.data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PaymentTypeData implements Serializable {

  @Serial
  private static final long serialVersionUID = -512472480117077137L;

  private Long id;

  private String name;

  private String description;

  private Boolean isCashPayment;

  private Integer position;

  public static PaymentTypeData instance(final Long id, final String name, final String description,
      final Boolean isCashPayment, final Integer position) {
    return new PaymentTypeData(id, name, description, isCashPayment, position);
  }

  public static PaymentTypeData instance(final Long id, final String name) {
    return new PaymentTypeData(id, name, null, null, null);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }

    if (!(o instanceof PaymentTypeData that)) {
      return false;
    }

    return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(
        description, that.description)
        && Objects.equals(isCashPayment, that.isCashPayment) && Objects.equals(position,
        that.position);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, description, isCashPayment, position);
  }
}
