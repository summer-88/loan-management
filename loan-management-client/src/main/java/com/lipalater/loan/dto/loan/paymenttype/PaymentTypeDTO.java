package com.lipalater.loan.dto.loan.paymenttype;

import com.lipalater.loan.dto.shared.DTO;
import lombok.Data;

@Data
public class PaymentTypeDTO extends DTO {

  private Long id;

  private String name;

  private String description;

  private Boolean isCashPayment;

  private Integer position;
}
