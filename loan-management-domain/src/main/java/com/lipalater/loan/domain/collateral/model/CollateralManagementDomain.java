package com.lipalater.loan.domain.collateral.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.organisation.model.Currency;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

public class CollateralManagementDomain extends AuditableModel {

  private String name;

  private String quality;

  private BigDecimal basePrice;

  private String unitType;

  private BigDecimal pctToBase;

  private Currency currency;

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

  public String getQuality() {
    return this.quality;
  }

  public String getUnitType() {
    return this.unitType;
  }

  public Currency getCurrency() {
    return this.currency;
  }

  public BigDecimal getBasePrice() {
    return this.basePrice;
  }

  public BigDecimal getPctToBase() {
    return this.pctToBase;
  }

  public String getName() {
    return this.name;
  }

  public Set<ClientCollateralManagement> getClientCollateralManagements() {
    return this.clientCollateralManagements;
  }

}
