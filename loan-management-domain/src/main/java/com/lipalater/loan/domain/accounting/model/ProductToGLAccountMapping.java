package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.BaseModel;
import com.lipalater.loan.domain.loan.model.LoanChargeProduct;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.domain.shared.Entity;
import com.lipalater.loan.dto.accounting.enums.PortfolioProductType;
import java.io.Serial;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class ProductToGLAccountMapping extends BaseModel implements
    Entity<ProductToGLAccountMapping, Long> {

  @Serial
  private static final long serialVersionUID = 5635062147561295447L;

  private GLAccount glAccount;

  private Long productId;

  private PaymentType paymentType;

  private LoanChargeProduct charge;

  private PortfolioProductType productType;

  private int financialAccountType;

  public ProductToGLAccountMapping(final GLAccount glAccount, final Long productId,
      final PortfolioProductType productType,
      final int financialAccountType) {
    this(glAccount, productId, null, null, productType, financialAccountType);
  }

  public ProductToGLAccountMapping(final GLAccount glAccount, final Long productId,
      final PortfolioProductType productType, final int financialAccountType,
      final LoanChargeProduct charge) {
    this(glAccount, productId, null, charge, productType, financialAccountType);
  }

  public ProductToGLAccountMapping(final GLAccount glAccount, final Long productId,
      final PortfolioProductType productType, final int financialAccountType,
      final PaymentType paymentType) {
    this(glAccount, productId, paymentType, null, productType, financialAccountType);
  }

  public static ProductToGLAccountMapping createNew(final GLAccount glAccount, final Long productId,
      final PortfolioProductType productType,
      final int financialAccountType) {
    return new ProductToGLAccountMapping(glAccount, productId, productType, financialAccountType);
  }

  @Override
  public Long id() {
    return getId();
  }
}
