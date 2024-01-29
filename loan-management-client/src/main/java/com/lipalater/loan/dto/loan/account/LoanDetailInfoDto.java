package com.lipalater.loan.dto.loan.account;

import com.lipalater.loan.dto.loan.enums.DayOfWeekType;
import com.lipalater.loan.dto.loan.enums.NthDayType;
import com.lipalater.loan.dto.product.loan.enums.InterestType;
import com.lipalater.loan.dto.product.loan.enums.PeriodFrequencyType;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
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

  private String linkedAccount; // no value yet

  private InterestType interestType;

  private NthDayType nthDayType; // no value yet

  private DayOfWeekType dayOfWeekType; // no value yet

  private String signature; // no value yet

  private String loanProductName;

  private String loanPurpose;

  private BigDecimal internalRateOfReturn; // no value yet, APR in page

  private BigDecimal effectiveInterestRate; // no value yet, EIR in page

  private List<LoanChargeDto> chargeList = new ArrayList<>();

  private String originOfFunding;

  private Integer noOfGuarantors = 0;

  private Integer collateralValue = 0;

  private String originChannel;
}
