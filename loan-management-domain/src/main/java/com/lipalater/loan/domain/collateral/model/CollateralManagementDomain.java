package com.lipalater.loan.domain.collateral.model;

import com.lipalater.loan.domain.common.model.BaseEntity;
import com.lipalater.loan.domain.organisation.model.Currency;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serial;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_collateral_management")
public class CollateralManagementDomain extends BaseEntity<CollateralManagementDomain> {

  @Serial
  private static final long serialVersionUID = 4742018855497449390L;

  @Column(name = "name", length = 20, columnDefinition = " ")
  private String name;

  @Column(name = "quality", nullable = false, length = 40)
  private String quality;

  @Column(name = "base_price", nullable = false, scale = 5, precision = 20)
  private BigDecimal basePrice;

  @Column(name = "unit_type", nullable = false, length = 10)
  private String unitType;

  @Column(name = "pct_to_base", nullable = false, scale = 5, precision = 20)
  private BigDecimal pctToBase;

  @ManyToOne
  @JoinColumn(name = "currency")
  private Currency currency;

  @OneToMany(mappedBy = "collateral", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
  private Set<ClientCollateralManagement> clientCollateralManagements = new HashSet<>();

  public CollateralManagementDomain() {

  }

  private CollateralManagementDomain(final String quality, final BigDecimal basePrice,
      final String unitType, final BigDecimal pctToBase,
      final Currency currency, final String name) {
    this.basePrice = basePrice;
    this.currency = currency;
    this.pctToBase = pctToBase;
    this.unitType = unitType;
    this.quality = quality;
    this.name = name;
  }

}
