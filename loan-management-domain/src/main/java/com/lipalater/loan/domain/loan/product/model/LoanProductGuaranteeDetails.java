package com.lipalater.loan.domain.loan.product.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.dto.loan.product.PostLoanProductsRequest;
import java.io.Serial;
import java.math.BigDecimal;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


/**
 * Entity for capturing interest recalculation settings
 *
 * @author conflux
 */
@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class LoanProductGuaranteeDetails extends BaseModel {

  @Serial
  private static final long serialVersionUID = -5342232667015362534L;

  private LoanProduct loanProduct;

  private BigDecimal mandatoryGuarantee;

  private BigDecimal minimumGuaranteeFromOwnFunds;

  private BigDecimal minimumGuaranteeFromGuarantor;

  private LoanProductGuaranteeDetails(final BigDecimal mandatoryGuarantee,
      final BigDecimal minimumGuaranteeFromOwnFunds,
      final BigDecimal minimumGuaranteeFromGuarantor) {
    this.mandatoryGuarantee = mandatoryGuarantee;
    this.minimumGuaranteeFromGuarantor = minimumGuaranteeFromGuarantor;
    this.minimumGuaranteeFromOwnFunds = minimumGuaranteeFromOwnFunds;
  }

  public static LoanProductGuaranteeDetails createFrom(
      final PostLoanProductsRequest postLoanProductsRequest) {

    final BigDecimal mandatoryGuarantee = postLoanProductsRequest.getMandatoryGuarantee();
    final BigDecimal minimumGuaranteeFromGuarantor = postLoanProductsRequest.getMinimumGuaranteeFromGuarantor();
    final BigDecimal minimumGuaranteeFromOwnFunds = postLoanProductsRequest.getMinimumGuaranteeFromOwnFunds();

    return new LoanProductGuaranteeDetails(mandatoryGuarantee, minimumGuaranteeFromOwnFunds,
        minimumGuaranteeFromGuarantor);
  }

  public void updateProduct(final LoanProduct loanProduct) {
    this.loanProduct = loanProduct;
  }

}
