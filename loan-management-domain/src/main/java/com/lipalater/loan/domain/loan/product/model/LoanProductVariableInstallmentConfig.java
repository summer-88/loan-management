package com.lipalater.loan.domain.loan.product.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.io.Serial;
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
@Table(name = "m_product_loan_variable_installment_config")
public class LoanProductVariableInstallmentConfig extends
    BaseEntity<LoanProductVariableInstallmentConfig> {

  @Serial
  private static final long serialVersionUID = 6107196543958879357L;

  @OneToOne
  @JoinColumn(name = "loan_product_id", nullable = false)
  private LoanProduct loanProduct;
  @Column(name = "minimum_gap")
  private Integer minimumGap;
  @Column(name = "maximum_gap")
  private Integer maximumGap;

  public LoanProductVariableInstallmentConfig(final LoanProduct loanProduct,
      final Integer minimumGap, final Integer maximumGap) {
    this.loanProduct = loanProduct;
    this.minimumGap = minimumGap;
    this.maximumGap = maximumGap;
  }

}
