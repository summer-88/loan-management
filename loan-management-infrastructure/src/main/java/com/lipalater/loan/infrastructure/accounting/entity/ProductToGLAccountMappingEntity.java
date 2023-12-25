package com.lipalater.loan.infrastructure.accounting.entity;

import com.lipalater.loan.dto.accounting.enums.PortfolioProductType;
import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import com.lipalater.loan.infrastructure.loan.entity.LoanChargeProductEntity;
import com.lipalater.loan.infrastructure.organisation.entity.PaymentTypeEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.io.Serial;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "acc_product_mapping", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"product_id", "product_type", "financial_account_type",
        "payment_type"}, name = "financial_action")})
public class ProductToGLAccountMappingEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 7976518609928453404L;

  @ManyToOne(optional = true)
  @JoinColumn(name = "gl_account_id")
  private GLAccountEntity glAccount;

  @Column(name = "product_id", nullable = true)
  private Long productId;

  @ManyToOne
  @JoinColumn(name = "payment_type", nullable = true)
  private PaymentTypeEntity paymentType;

  @ManyToOne
  @JoinColumn(name = "charge_id", nullable = true)
  private LoanChargeProductEntity charge;

  @Enumerated(EnumType.STRING)
  @Column(name = "product_type", nullable = true)
  private PortfolioProductType productType;

  @Column(name = "financial_account_type", nullable = true)
  private int financialAccountType;
}
