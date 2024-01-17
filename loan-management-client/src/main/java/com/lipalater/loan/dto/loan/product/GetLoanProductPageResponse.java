package com.lipalater.loan.dto.loan.product;

import com.lipalater.loan.dto.loan.product.enums.AmortizationType;
import com.lipalater.loan.dto.loan.product.enums.InterestCalculationPeriodType;
import com.lipalater.loan.dto.loan.product.enums.InterestType;
import com.lipalater.loan.dto.loan.product.enums.TransactionProcessingStrategy;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "GetLoanProductPageResponse")
public class GetLoanProductPageResponse implements Serializable {

  @Serial
  private static final long serialVersionUID = 530313438611030516L;

  private Long id;

  private String name;

  private String shortName;

  private String description;

  private String productGroup;

  private AmortizationType amortizationType;

  private InterestType interestType;

  private InterestCalculationPeriodType interestCalculationPeriodType;

  private TransactionProcessingStrategy transactionProcessingStrategy;
}
