package com.lipalater.loan.dto.loan.account;

import com.lipalater.loan.dto.loan.product.enums.InterestType;
import com.lipalater.loan.dto.loan.product.enums.PeriodFrequencyType;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "LoanDetailInfoDto")
public class LoanDetailInfoDto implements Serializable {

  @Serial
  private static final long serialVersionUID = 5521319697513286628L;

  private String accountNumber;

  private BigDecimal approvedPrincipal;

  private BigDecimal interestRatePerPeriod;

  private PeriodFrequencyType interestRatePeriodFrequencyType;

  private Integer termFrequency;

  private PeriodFrequencyType termPeriodFrequencyType;

  private Integer repaymentEvery;

  private PeriodFrequencyType repaymentPeriodFrequencyType;

  private String linkedAccount; // TODO

  private InterestType interestType;

}
