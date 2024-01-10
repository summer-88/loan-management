package com.lipalater.loan.dto.customer.identification;

import com.lipalater.loan.dto.shared.DTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerIdentificationDTO extends DTO {

  private Long id;

  private Long customerId;

  private String identifierType;

  private String documentKey;

  private String description;
}
