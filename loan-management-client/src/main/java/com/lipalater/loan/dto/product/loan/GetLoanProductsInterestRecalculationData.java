package com.lipalater.loan.dto.product.loan;


import com.lipalater.loan.dto.product.loan.enums.InterestRecalculationCompoundingMethod;
import com.lipalater.loan.dto.product.loan.enums.LoanPreClosureInterestCalculationStrategy;
import com.lipalater.loan.dto.product.loan.enums.LoanRescheduleStrategyMethod;
import com.lipalater.loan.dto.product.loan.enums.RecalculationFrequencyType;
import com.lipalater.loan.dto.product.loan.enums.RecalculationRestFrequencyType;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serial;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "GetLoanProductsInterestRecalculationData")
public class GetLoanProductsInterestRecalculationData implements Serializable {

  @Serial
  private static final long serialVersionUID = 5419845647668941938L;

  @Schema(example = "3")
  private Long id;
  @Schema(example = "1")
  private Long productId;
  private InterestRecalculationCompoundingMethod interestRecalculationCompoundingType;
  private RecalculationFrequencyType interestRecalculationCompoundingFrequencyType;
  private LoanRescheduleStrategyMethod rescheduleStrategyType;
  private RecalculationRestFrequencyType recalculationRestFrequencyType;
  @Schema(example = "1")
  private Integer recalculationRestFrequencyInterval;
  private LoanPreClosureInterestCalculationStrategy preClosureInterestCalculationStrategy;
  @Schema(example = "true")
  private Boolean isArrearsBasedOnOriginalSchedule;
  @Schema(example = "1")
  private Integer recalculationCompoundingFrequencyInterval;
  @Schema(example = "1")
  private Integer recalculationCompoundingFrequencyOnDayType;
}
