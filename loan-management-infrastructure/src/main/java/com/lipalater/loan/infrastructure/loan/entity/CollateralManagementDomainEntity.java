package com.lipalater.loan.infrastructure.loan.entity;

import com.lipalater.loan.infrastructure.common.entity.BaseEntity;
import com.lipalater.loan.infrastructure.organisation.entity.CurrencyEntity;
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
import lombok.ToString;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

@Getter
@Setter
@ToString
@DynamicInsert
@DynamicUpdate
@Entity
@Table(name = "m_collateral_management")
public class CollateralManagementDomainEntity extends BaseEntity {

  @Serial
  private static final long serialVersionUID = 148802979224926741L;

  @Column(name = "name", length = 20)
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
  private CurrencyEntity currency;

  @OneToMany(mappedBy = "collateral", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
  private Set<ClientCollateralManagementEntity> clientCollateralManagements = new HashSet<>();
}
