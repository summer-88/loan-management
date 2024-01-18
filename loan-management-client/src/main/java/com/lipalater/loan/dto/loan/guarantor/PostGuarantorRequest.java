package com.lipalater.loan.dto.loan.guarantor;

import com.lipalater.loan.dto.loan.guarantor.enums.GuarantorType;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostGuarantorRequest implements Serializable {

  @Serial
  private static final long serialVersionUID = 7801021922911636112L;

  private Long clientRelationshipTypeId;

  private GuarantorType guarantorType;

  private Long entityId;

  private Long savingsId;

  private BigDecimal amount;

  private String firstName;

  private String lastName;

}
