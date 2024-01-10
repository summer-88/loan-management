package com.lipalater.loan.dto.customer.blacklist;

import com.lipalater.loan.dto.customer.enums.IdentifierType;
import com.lipalater.loan.dto.shared.DTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerBlacklistDTO extends DTO {

  private Long id;

  private IdentifierType identifierType;

  private String documentKey;

  private String note;

  private Long customerId;

  private String displayName;
}
