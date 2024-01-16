package com.lipalater.loan.domain.accounting.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.loan.product.model.ChargeProduct;
import com.lipalater.loan.domain.organisation.model.PaymentType;
import com.lipalater.loan.dto.accounting.enums.PortfolioProductType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.io.Serial;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Setter
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "acc_product_mapping", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"product_id", "product_type",
        "financial_account_type", "payment_type"}, name = "financial_action")})
public class ProductToGLAccountMapping extends BaseEntity<ProductToGLAccountMapping> {

  @Serial
  private static final long serialVersionUID = 5635062147561295447L;
  @ManyToOne(optional = true)
  @JoinColumn(name = "gl_account_id")
  private GLAccount glAccount;
  @Column(name = "product_id", nullable = true)
  private Long productId;
  @ManyToOne
  @JoinColumn(name = "payment_type", nullable = true)
  private PaymentType paymentType;
  @ManyToOne
  @JoinColumn(name = "charge_product_id", nullable = true)
  private ChargeProduct charge;
  @Enumerated(EnumType.STRING)
  @Column(name = "product_type", nullable = true)
  private PortfolioProductType productType;
  @Column(name = "financial_account_type", nullable = true)
  private int financialAccountType;

  public ProductToGLAccountMapping(final GLAccount glAccount, final Long productId,
      final PortfolioProductType productType,
      final int financialAccountType) {
    this(glAccount, productId, null, null, productType, financialAccountType);
  }

  public ProductToGLAccountMapping(final GLAccount glAccount, final Long productId,
      final PortfolioProductType productType, final int financialAccountType,
      final ChargeProduct charge) {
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

}
