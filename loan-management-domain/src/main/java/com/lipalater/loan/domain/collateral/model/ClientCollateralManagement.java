package com.lipalater.loan.domain.collateral.model;

import com.lipalater.loan.domain.common.model.AuditableModel;
import com.lipalater.loan.domain.customer.model.Customer;
import com.lipalater.loan.domain.loan.account.model.LoanCollateralManagement;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;


public class ClientCollateralManagement extends AuditableModel {

  private BigDecimal quantity;

  private Customer client;

  private CollateralManagementDomain collateral;

  private Set<LoanCollateralManagement> loanCollateralManagementSet = new HashSet<>();

  public ClientCollateralManagement() {

  }

  public ClientCollateralManagement(final BigDecimal quantity, final Customer client) {
    this.client = client;
    this.quantity = quantity;
  }

  public ClientCollateralManagement(final BigDecimal quantity) {
    this.quantity = quantity;
  }

  private ClientCollateralManagement(final BigDecimal quantity, final Customer client,
      final CollateralManagementDomain collateralManagementData) {
    this.quantity = quantity;
    this.client = client;
    this.collateral = collateralManagementData;
  }

  public static ClientCollateralManagement createNew(final BigDecimal quantity,
      final Customer client,
      final CollateralManagementDomain collateral) {
    return new ClientCollateralManagement(quantity, client, collateral);
  }

  public BigDecimal getTotal() {
    if (BigDecimal.ZERO.compareTo(this.quantity) == 0) {
      return BigDecimal.ZERO;
    }
    return this.quantity.multiply(getCollaterals().getBasePrice());
  }

  public BigDecimal getTotalCollateral(BigDecimal total) {
    if (BigDecimal.ZERO.compareTo(total) == 0) {
      return BigDecimal.ZERO;
    }
    return total.multiply(getCollaterals().getPctToBase().divide(BigDecimal.valueOf(100)));
  }

  public void updateQuantity(BigDecimal quantity) {
    this.quantity = quantity;
  }

  public void updateQuantityAfterLoanClosed(BigDecimal quantity) {
    this.quantity = this.quantity.add(quantity);
  }

  public BigDecimal getQuantity() {
    return this.quantity;
  }

  public CollateralManagementDomain getCollaterals() {
    return this.collateral;
  }

  public Set<LoanCollateralManagement> getLoanCollateralManagementSet() {
    return this.loanCollateralManagementSet;
  }

}
