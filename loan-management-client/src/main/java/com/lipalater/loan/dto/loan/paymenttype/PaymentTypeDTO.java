package com.lipalater.loan.dto.loan.paymenttype;

import com.lipalater.loan.dto.shared.DTO;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentTypeDTO extends DTO {

  @Serial
  private static final long serialVersionUID = -5829691858833970035L;

  private Long id;

  private String name;

  private String description;

  private Boolean isCashPayment;

  private Integer position;
}
