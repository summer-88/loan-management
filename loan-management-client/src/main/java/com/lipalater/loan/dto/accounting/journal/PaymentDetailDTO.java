package com.lipalater.loan.dto.accounting.journal;

import com.lipalater.loan.dto.shared.DTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentDetailDTO extends DTO {

  private Long paymentTypeId;

  private String paymentTypeName;

  private String accountNumber;

  private String checkNumber;

  private String routingCode;

  private String receiptNumber;

  private String bankNumber;
}
