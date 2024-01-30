package com.lipalater.loan.domain.loan.product.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.dto.product.loan.PostLoanProductsRequest;
import com.lipalater.loan.dto.product.loan.data.LoanProductGuaranteeData;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.io.Serial;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_product_loan_guarantee_details")
public class LoanProductGuaranteeDetails extends BaseEntity<LoanProductGuaranteeDetails> {

  @Serial
  private static final long serialVersionUID = -5342232667015362534L;
  @OneToOne
  @JoinColumn(name = "loan_product_id", nullable = false)
  private LoanProduct loanProduct;
  @Column(name = "mandatory_guarantee", scale = 6, precision = 19, nullable = false)
  private BigDecimal mandatoryGuarantee;
  @Column(name = "minimum_guarantee_from_own_funds", scale = 6, precision = 19)
  private BigDecimal minimumGuaranteeFromOwnFunds;
  @Column(name = "minimum_guarantee_from_guarantor_funds", scale = 6, precision = 19)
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

  public LoanProductGuaranteeData toData() {
    return new LoanProductGuaranteeData(getId(), getLoanProduct().id(), getMandatoryGuarantee(),
        getMinimumGuaranteeFromOwnFunds(), getMinimumGuaranteeFromGuarantor());
  }

}
